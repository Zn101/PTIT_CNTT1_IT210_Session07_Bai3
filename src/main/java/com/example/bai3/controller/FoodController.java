package com.example.bai3.controller;

import com.example.bai3.model.Food;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

@Controller
@RequestMapping("/merchant/food")
public class FoodController {

    private static List<Food> inMemoryFoodDb = new ArrayList<>();

    @GetMapping("/add")
    public String showAddForm(Model model) {
        model.addAttribute("food", new Food());
        return "food-add-form";
    }

    @PostMapping("/add")
    public String processAddFood(Food food,
                                 @RequestParam("image") MultipartFile file,
                                 Model model) {
        try {
            if (food.getPrice() < 0) {
                model.addAttribute("error", "Giá tiền không được phép nhỏ hơn 0!");
                return "food-add-form";
            }

            if (file.isEmpty()) {
                model.addAttribute("error", "Vui lòng đính kèm hình ảnh món ăn!");
                return "food-add-form";
            }

            String contentType = file.getContentType();
            if (contentType == null || !contentType.startsWith("image/")) {
                model.addAttribute("error", "Định dạng file không hợp lệ. Chỉ chấp nhận ảnh!");
                return "food-add-form";
            }

            // [ĐÃ SỬA]: Cập nhật chính xác đường dẫn thư mục đích trên ổ E:
            String uploadDirPath = "E:/APP/TOMCAT/apache-tomcat-11.0.20/webapps/RikkeiFood_Temp/";

            // Lấy tên ảnh gốc và lưu file
            String fileName = file.getOriginalFilename();
            File destFile = new File(uploadDirPath + fileName);
            file.transferTo(destFile);

            // Vì lưu trong webapps, ta chỉ cần lưu tên file hoặc đường dẫn ảo để html đọc được
            // Không cần lưu cả chuỗi dài E:/APP/TOMCAT... nữa
            food.setImagePath(fileName);
            inMemoryFoodDb.add(food);

            System.out.println("\n--- [LOG] THÊM MÓN ĂN THÀNH CÔNG ---");
            System.out.println("Món ăn: " + food.getName());
            System.out.println("Giá: " + food.getPrice());
            System.out.println("Lưu tại: " + destFile.getAbsolutePath());
            System.out.println("Tổng số món: " + inMemoryFoodDb.size());
            System.out.println("------------------------------------\n");

            model.addAttribute("savedFood", food);
            return "food-success";

        } catch (IOException e) {
            model.addAttribute("error", "Có lỗi xảy ra khi lưu file: " + e.getMessage());
            return "food-add-form";
        }
    }
}