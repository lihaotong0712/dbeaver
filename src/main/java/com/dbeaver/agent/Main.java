package com.dbeaver.agent;

import com.dbeaver.lm.api.LMLicenseType;
import com.dbeaver.lm.api.LMProductType;

import java.util.Scanner;
import java.util.Set;

public class Main {
    public static Set<String> productIds = Set.of("dbeaver-ue", "dbeaver-ee", "dbeaver-le", "dbeaver-te", "dbvr-pro");
    public static Set<String> productVersions = Set.of("26.0", "26.1", "26.2", "26.3");

    public static void main(String[] args) {
        try {
            Scanner scanner = new Scanner(System.in);
            System.out.printf("Product Id %s：", productIds);
            String productId = scanner.nextLine().trim();
            if (!productIds.contains(productId)) {
                throw new IllegalArgumentException("Invalid Product ID");
            }
            System.out.printf("Product Version %s: ", productVersions);
            String productVersion = scanner.nextLine().trim();
            if (!productVersions.contains(productVersion)) {
                throw new IllegalArgumentException("Invalid Product Version");
            }
            String id;
            String name;
            String description;
            String owner;
            boolean server;

            switch (productId) {
                case "dbeaver-ue" -> {
                    id = "dbeaver-ue";
                    name = "DBeaver Ultimate";
                    description = "DBeaver Ultimate Edition";
                    owner = "Ultimate User";
                    server = false;
                }
                case "dbeaver-ee" -> {
                    id = "dbeaver-ee";
                    name = "DBeaver Enterprise";
                    description = "DBeaver Enterprise Edition";
                    owner = "Enterprise User";
                    server = false;
                }
                case "dbeaver-le" -> {
                    id = "dbeaver-le";
                    name = "DBeaver Lite";
                    description = "DBeaver Lite Edition";
                    owner = "Lite User";
                    server = false;
                }
                case "dbeaver-te" -> {
                    id = "cloudbeaver-dc";
                    name = "DBeaver Team";
                    description = "DBeaver Team Edition";
                    owner = "Team User";
                    server = true;
                }
                case "dbvr-pro" -> {
                    id = "dbvr-pro";
                    name = "dbvr";
                    description = "DBvr Pro Edition";
                    owner = "Headless User";
                    server = true;
                }
                default -> throw new IllegalArgumentException(
                        "Invalid Product ID: " + productId
                );
            }

            ProductInfo productInfo = new ProductInfo(
                    id,
                    "DB",
                    name,
                    description,
                    productVersion,
                    server ? LMProductType.SERVER : LMProductType.DESKTOP,
                    server ? LMLicenseType.TEAM : LMLicenseType.ULTIMATE,
                    server ? ProductInfo.SERVER_FLAG : ProductInfo.DESKTOP_FLAG
            );

            OwnerInfo ownerInfo = new OwnerInfo(
                    "080601",
                    "DBeaver Corporation",
                    owner,
                    "developer@dbeaver.com"
            );
            System.out.print("Custom Owner Info? [yN]");
            String input = scanner.nextLine().trim();
            if (input.equalsIgnoreCase("y")) {
                System.out.printf("Owner Id: [%s]", ownerInfo.id());
                String ownerId = scanner.nextLine().trim();
                if (ownerId.isEmpty()) {
                    throw new IllegalArgumentException("Invalid Owner ID");
                }
                System.out.printf("Owner Company: [%s]", ownerInfo.company());
                String ownerCompany = scanner.nextLine().trim();
                if (ownerCompany.isEmpty()) {
                    throw new IllegalArgumentException("Invalid Owner Company");
                }
                System.out.printf("Owner Name: [%s]", ownerInfo.name());
                String ownerName = scanner.nextLine().trim();
                if (ownerName.isEmpty()) {
                    throw new IllegalArgumentException("Invalid Owner Name");
                }
                System.out.printf("Owner Email: [%s]", ownerInfo.email());
                String ownerEmail = scanner.nextLine().trim();
                if (ownerEmail.isEmpty()) {
                    throw new IllegalArgumentException("Invalid Owner Email");
                }
                ownerInfo = new OwnerInfo(ownerId, ownerCompany, ownerName, ownerEmail);
            }
            License.generateLicense(productInfo, ownerInfo);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}