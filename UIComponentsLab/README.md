# Android 界面组件实验报告

## 一、实验基本信息

| 项目 | 内容 |
|---|---|
| 实验名称 | Android 界面组件实验 |
| 开发工具 | Android Studio |
| 开发语言 | JAVA + XML |
| 运行平台 | Android 模拟器 |

---

## 二、实验目的

- 掌握 ListView 与 SimpleAdapter 的列表展示方法
- 掌握自定义布局 AlertDialog 的创建与 setView() 用法
- 掌握 XML 菜单的定义与菜单项事件处理
- 掌握 ActionMode 上下文操作模式的实现
- 掌握 RecyclerView + Adapter + ViewHolder 的列表视图写法

---

## 三、实验内容
（在mainactivity有跳转到各个任务的按钮）

### 实验 1：Android ListView 的用法

#### 1. 实现思路

- 使用 `ListView` 配合 `SimpleAdapter` 展示动物列表，每项包含名称和图片
- 自定义列表项布局，左侧为名称、右侧为图片
- 点击列表项时用 `Toast` 显示选中项信息
- 单击列表项后发送一条通知，通知图标为应用图标，Title 为列表项内容，内容自拟

#### 2. 效果

<img width="572" height="1254" alt="image" src="https://github.com/user-attachments/assets/2f69269c-d33e-4007-940c-b05bc6dca7bb" />


---

### 实验 2：创建自定义布局的 AlertDialog

#### 1. 实现思路

- 新建自定义布局，包含标题栏 "ANDROID APP"、Username 和 Password 两个输入框
- 调用 `AlertDialog.Builder` 的 `setView()` 将布局添加到对话框中
- 设置 Sign in 和 Cancel 两个按钮，分别对应确认和取消操作

#### 2. 效果

<img width="528" height="486" alt="image" src="https://github.com/user-attachments/assets/e544ed8a-81df-45b6-b6fd-8a9248587f81" />


---

### 实验 3：使用 XML 定义菜单

#### 1. 实现思路

- 在 `res/menu/` 下用 XML 定义菜单
- 字体大小子菜单包含小、中、大三个选项，分别对应 10 号、16 号、20 号字，点击后设置测试文本字号
- 普通菜单项点击后弹出 Toast 提示
- 字体颜色子菜单包含红色和黑色两个选项，点击后设置测试文本颜色

#### 2. 效果

<img width="558" height="318" alt="image" src="https://github.com/user-attachments/assets/5a5790c7-aff6-4555-bf8d-541ce92e0e90" />


---

### 实验 4：创建上下文操作模式（ActionMode）的上下文菜单

#### 1. 实现思路

- 使用 `ListView` 展示列表项，每项包含图标和名称
- 长按列表项进入 ActionMode，标题栏显示选中数量和删除图标

#### 2. 效果

<img width="560" height="538" alt="image" src="https://github.com/user-attachments/assets/3d624ffc-2629-438d-a751-49bf2a2d8a83" />

---

### 实验 5：使用 RecyclerView 实现列表视图效果

#### 1. 实现思路

- 沿用实验 1 的动物图片资源，列表项包含图片和名称
- 使用 `RecyclerView` 配合 `Adapter` 与 `ViewHolder` 展示数据
- 单击列表项显示名称，并向列表增加一条记录，列表立即更新
- 验证实际效果：滚动正常、点击对象正确、更新后无错位

#### 2. 效果

<img width="578" height="1270" alt="image" src="https://github.com/user-attachments/assets/e799905a-3d78-48e3-b021-453a61c63c43" />


---


## 四、结论

通过本次实验，掌握了 ListView + SimpleAdapter、自定义 AlertDialog、XML 菜单、ActionMode 上下文菜单以及 RecyclerView + Adapter + ViewHolder 的用法，理解了列表数据绑定、菜单事件处理和列表项状态更新的基本流程。
