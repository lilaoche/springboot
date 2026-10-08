package com.example.controller;

import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.io.IoUtil;
import cn.hutool.json.JSON;
import cn.hutool.poi.excel.ExcelUtil;
import cn.hutool.poi.excel.ExcelWriter;
import com.example.common.Result;
import com.example.entity.Params;
import com.example.entity.Type;
import com.example.exception.CustomException;
import com.example.service.TypeService;
import com.github.pagehelper.PageInfo;
import com.mysql.cj.util.StringUtils;
import org.apache.poi.util.StringUtil;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import javax.annotation.Resource;
import javax.servlet.ServletOutputStream;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.lang.reflect.Array;
import java.net.URLEncoder;
import java.util.*;
import java.util.stream.Collectors;

@CrossOrigin
@RestController
@RequestMapping("/type")
public class TypeController {

    @Resource
    private TypeService typeService;

    //查询所有分类信息
    @GetMapping
    public Result findAll() {
        return Result.success(typeService.findAll());
    }

    @PostMapping
    //@RequestBody用来接收前端传递给后端的json字符串中的数据的(请求体中的数据的)，所以只能发送POST请求
    public Result save(@RequestBody Type type) {
        if (type.getId() == null) {
            typeService.add(type);
        } else {
            typeService.update(type);
        }
        return Result.success();
    }

    @GetMapping("/search")
    public Result findBySearch(Params params) {
        PageInfo<Type> info = typeService.findBySearch(params);
        return Result.success(info);
    }

    @DeleteMapping("/{id}")
    //@PathVariable将URL中占位符参数，绑定到控制器处理方法的入参中:URL 中的 {xxx} 占位符可以通过
    public Result delete(@PathVariable Integer id) {
        typeService.delete(id);
        return Result.success();
    }

    //PUT方法用于将数据添加到指定的URL中
    //批量删除
    @PutMapping("/delBatch")
    public Result delBatch(@RequestBody List<Type> list) {
        for (Type type : list) {
            typeService.delete(type.getId());
        }
        //返回结果
        return Result.success();
    }

//    @GetMapping("/export")
//    //HttpServletResponse：给客户端响应一些信息
//    public Result export(HttpServletResponse response,@RequestParam("ids") String ids) throws IOException {
//        // 思考：
//        // 要一行一行的组装数据，塞到一个list里面
//        // 每一行数据，其实就对应数据库表中的一行数据，也就是对应Java的一个实体类Type
//        // 我们怎么知道它某一列就是对应某个表头呢？？ 需要映射数据，我们需要一个Map<key,value>，把这个map塞到list里
//
//        // 干！
//        // 1. 从数据库中查询出所有数据
////        List<Type> all = typeService.findAll();
//        //1，根据id从数据库中找出数据
//
//    }

    @GetMapping("/export")
    public Result export(HttpServletResponse response,@RequestParam(value = "ids",required = false) String ids) throws IOException {
        // 1. 从数据库中查询出所有数据
        if(!StringUtils.isNullOrEmpty(ids)){
            List<String> result = Arrays.asList(ids.split(","));
            List<Type> all  = typeService.findById(result);
            if (CollectionUtil.isEmpty(all)) {
                throw new CustomException("未找到数据");
            }
            // 2. 定义一个 List，存储处理之后的数据，用于塞到 list 里
            List<Map<String, Object>> list = new ArrayList<>(all.size());
            // 3. 定义Map<key,value> 出来，遍历每一条数据，然后封装到 Map<key,value> 里，把这个 map 塞到 list 里
            for (Type type : all) {
                Map<String, Object> row = new HashMap<>();
                row.put("分类名称", type.getName());
                row.put("分类描述", type.getDescription());
                list.add(row);
            }
            // 4. 创建一个 ExcelWriter，把 list 数据用这个writer写出来（生成出来）
            ExcelWriter wr = ExcelUtil.getWriter(true);
            wr.write(list, true);
            // 5. 把这个 excel 下载下来
            response.setContentType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet;charset=utf-8");
            response.setHeader("Content-Disposition","attachment;filename="+ URLEncoder.encode("图书分类表","UTF-8")+".xlsx");
            ServletOutputStream out = response.getOutputStream();
            wr.flush(out, true);
            wr.close();
            IoUtil.close(System.out);
            return Result.success();
        }
        List<Type> all = typeService.findAll();
        //1，根据id从数据库中找出数据
//        List<Type> all  = typeService.findById(id);
        //前端页面返回【{"code":"-1","msg":"未找到数据","data":null}】
        if (CollectionUtil.isEmpty(all)) {
            throw new CustomException("未找到数据");
        }

        // 2. 定义一个 List，存储处理之后的数据，用于塞到 list 里
        List<Map<String, Object>> list = new ArrayList<>(all.size());

        // 3. 定义Map<key,value> 出来，遍历每一条数据，然后封装到 Map<key,value> 里，把这个 map 塞到 list 里
        for (Type type : all) {
            Map<String, Object> row = new HashMap<>();
            row.put("分类名称", type.getName());
            row.put("分类描述", type.getDescription());

            list.add(row);
        }

        // 4. 创建一个 ExcelWriter，把 list 数据用这个writer写出来（生成出来）
        ExcelWriter wr = ExcelUtil.getWriter(true);
        wr.write(list, true);

        // 5. 把这个 excel 下载下来
        response.setContentType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet;charset=utf-8");
        response.setHeader("Content-Disposition","attachment;filename="+ URLEncoder.encode("图书分类表","UTF-8")+".xlsx");
        ServletOutputStream out = response.getOutputStream();
        wr.flush(out, true);
        wr.close();
        IoUtil.close(System.out);
        return Result.success();
    }
    @PostMapping("/upload")
    //MultipartFile是SpringMVC提供简化上传操作的工具类
    public Result upload(MultipartFile file) throws IOException {
        if (file.isEmpty()) {
            return Result.error("上传文件不能为空");
        }
        System.out.println("hahaha");
        List<Type> infoList = ExcelUtil.getReader(file.getInputStream()).readAll(Type.class);
        if (CollectionUtil.isEmpty(infoList)) {
            return Result.error("文件中没有有效数据");
        }
        // 2. 提取所有导入的分类名称（去空处理）
        List<String> importNames = infoList.stream()
                .map(Type::getName)
                .filter(Objects::nonNull)
                .filter(name -> !name.trim().isEmpty())
                .collect(Collectors.toList());
        // 3. 检查Excel内部是否有重复名称
        Set<String> duplicateInExcel = new HashSet<>();
        Set<String> tempSet = new HashSet<>();
        for (String name : importNames) {
            if (!tempSet.add(name)) {
                duplicateInExcel.add(name);
            }
        }
        if (!duplicateInExcel.isEmpty()) {
            return Result.error("导入失败，Excel中存在重复分类：" + String.join("、", duplicateInExcel));
        }
        // 4. 检查数据库中是否已存在相同名称的分类
        List<String> existNames = typeService.findExistingNames(importNames);
        if (!existNames.isEmpty()) {
            return Result.error("导入失败，以下分类已存在：" + String.join("、", existNames));
        }
        // 5. 校验通过，执行批量导入
        try {
            typeService.batchAdd(infoList);
            return Result.success("导入成功，共导入" + infoList.size() + "条数据");
        } catch (Exception e) {
            e.printStackTrace();
            return Result.error("导入失败：" + e.getMessage());
        }
//        //抛出异常数据，不影响后面正常的数据导入
//        if (!CollectionUtil.isEmpty(infoList)) {
//            for (Type type : infoList) {
//                try {
//                    typeService.add(type);
//                } catch (Exception e) {
//                    e.printStackTrace();
//                }
//            }
//        }
//        return Result.success();
    }

}
