package com.marginalia;

import com.marginalia.service.MenuService;
import com.marginalia.service.OrderService;
import com.marginalia.service.PricingService;
import com.marginalia.service.ReceiptService;
import com.marginalia.ui.OrderScreen;
import com.marginalia.ui.StartScreen;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        MenuService menuService = new MenuService();
        OrderService orderService = new OrderService();
        PricingService pricingService = new PricingService();
        ReceiptService receiptService = new ReceiptService(pricingService);

        orderService.startNewOrder();

        new StartScreen().print();
        new OrderScreen(scanner, menuService, orderService, pricingService, receiptService).print();

        scanner.close();
    }
}