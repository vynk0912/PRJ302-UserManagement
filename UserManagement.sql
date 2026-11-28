CREATE DATABASE [UserManagement];
GO
USE [UserManagement];
GO

-- 1. Bảng Users
CREATE TABLE [dbo].[tblUsers](
    [uID] [nvarchar](50) NOT NULL PRIMARY KEY,
    [name] [nvarchar](50) NULL,
    [password] [nvarchar](50) NULL,
    [roleID] [nvarchar](50) NULL,
    [status] [bit] NULL DEFAULT 1
);
GO

-- 2. Bảng Products
CREATE TABLE [dbo].[tblProducts](
    [id] [int] IDENTITY(1,1) NOT NULL PRIMARY KEY,
    [name] [nvarchar](255) NOT NULL,
    [description] [nvarchar](1000) NULL,
    [price] [decimal](12, 2) NOT NULL,
    [quantity] [int] NOT NULL DEFAULT 0,
    [status] [bit] NOT NULL DEFAULT 1
);
GO

-- 3. Bảng Order
CREATE TABLE [dbo].[tblOrder](
    [orderID] [int] IDENTITY(1,1) NOT NULL PRIMARY KEY,
    [uID] [nvarchar](50) NOT NULL FOREIGN KEY REFERENCES [dbo].[tblUsers]([uID]),
    [orderDate] [datetime] NOT NULL,
    [total] [decimal](10, 2) NOT NULL,
    [status] [bit] NOT NULL
);
GO

-- 4. Bảng OrderDetail
CREATE TABLE [dbo].[tblOrderDetail](
    [detailID] [int] IDENTITY(1,1) NOT NULL PRIMARY KEY,
    [orderID] [int] NOT NULL FOREIGN KEY REFERENCES [dbo].[tblOrder]([orderID]),
    [productID] [int] NOT NULL FOREIGN KEY REFERENCES [dbo].[tblProducts]([id]),
    [quantity] [int] NOT NULL,
    [price] [decimal](10, 2) NOT NULL
);
GO

-- Dữ liệu mẫu Users (đã dọn sạch dữ liệu test rác)
INSERT INTO [dbo].[tblUsers] ([uID], [name], [password], [roleID], [status]) VALUES 
(N'admin', N'System Admin', N'1', N'AD', 1),
(N'SE184994', N'Khanh Vy', N'1', N'US', 1),
(N'SE140103', N'Minh Anh', N'1', N'US', 1),
(N'SE140119', N'Hoang Nam', N'1', N'US', 1);
GO

-- Dữ liệu mẫu Products
SET IDENTITY_INSERT [dbo].[tblProducts] ON;
INSERT INTO [dbo].[tblProducts] ([id], [name], [description], [price], [quantity], [status]) VALUES 
(1, N'Dell 24-inch LED Monitor', N'24-inch Full HD LED monitor with HDMI and DisplayPort connectivity.', 179.99, 28, 1),
(2, N'Logitech MX Master 3S', N'Wireless ergonomic mouse with advanced tracking and customizable buttons.', 99.99, 41, 1),
(3, N'Logitech K780 Wireless Keyboard', N'Multi-device wireless keyboard with a comfortable full-size layout.', 69.99, 41, 1),
(4, N'Kingston 16GB DDR4 RAM', N'16GB DDR4 desktop memory module with a speed of 3200MHz.', 39.99, 80, 1),
(5, N'Samsung 1TB NVMe SSD', N'1TB PCIe NVMe solid state drive designed for fast storage performance.', 89.99, 59, 1),
(6, N'Seagate 2TB External HDD', N'Portable 2TB external hard drive with USB 3.0 connectivity.', 64.99, 45, 1),
(7, N'Intel Core i5-13400 Processor', N'Desktop processor with multiple cores designed for productivity and gaming.', 219.99, 25, 1),
(8, N'AMD Ryzen 7 7700 Processor', N'High-performance desktop processor suitable for gaming and professional workloads.', 289.99, 10, 1),
(9, N'NVIDIA GeForce RTX 4060 Graphics Card', N'Dedicated graphics card for gaming, content creation, and AI workloads.', 299.99, 18, 1),
(10, N'ASUS Prime B760M Motherboard', N'Micro-ATX motherboard supporting Intel processors and DDR5 memory.', 149.99, 30, 1);
SET IDENTITY_INSERT [dbo].[tblProducts] OFF;
GO

-- Dữ liệu mẫu Orders & OrderDetails
SET IDENTITY_INSERT [dbo].[tblOrder] ON;
INSERT INTO [dbo].[tblOrder] ([orderID], [uID], [orderDate], [total], [status]) VALUES 
(1, N'SE140119', '2026-10-22 08:13:07', 279.98, 1),
(2, N'SE140103', '2026-11-02 07:36:10', 179.99, 1),
(3, N'SE140103', '2026-11-04 19:41:57', 3149.88, 1);
SET IDENTITY_INSERT [dbo].[tblOrder] OFF;
GO

SET IDENTITY_INSERT [dbo].[tblOrderDetail] ON;
INSERT INTO [dbo].[tblOrderDetail] ([detailID], [orderID], [productID], [quantity], [price]) VALUES 
(1, 1, 1, 1, 179.99),
(2, 1, 2, 1, 99.99),
(3, 2, 1, 1, 179.99),
(4, 3, 1, 1, 179.99),
(5, 3, 3, 1, 69.99),
(6, 3, 8, 10, 289.99);
SET IDENTITY_INSERT [dbo].[tblOrderDetail] OFF;
GO