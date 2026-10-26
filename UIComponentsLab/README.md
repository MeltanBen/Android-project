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

主布局放置 `ListView`，列表项采用横向 `LinearLayout`（左字右图）。通过 `SimpleAdapter` 将数据源绑定到对应控件。添加 `setOnItemClickListener`，点击时弹出 `Toast`，并创建 `NotificationChannel` 发送通知。为防止错位，用变量记录上次点击位置并重置背景色

#### 2. 效果

<img width="572" height="1254" alt="image" src="https://github.com/user-attachments/assets/2f69269c-d33e-4007-940c-b05bc6dca7bb" />


---

### 实验 2：创建自定义布局的 AlertDialog

#### 1. 实现思路

新建 `dialog_login.xml`，顶部放置黄色背景标题，下方放置两个输入框。在主界面点击按钮时，利用 `LayoutInflater` 将 XML 转为 `View`，调用 `AlertDialog.Builder.setView()` 将布局塞入，并配置 Cancel 和 Sign in 按钮。

#### 2. 效果

<img width="528" height="486" alt="image" src="https://github.com/user-attachments/assets/e544ed8a-81df-45b6-b6fd-8a9248587f81" />


---

### 实验 3：使用 XML 定义菜单

#### 1. 实现思路

在 `res/menu/` 下编写菜单 XML，通过嵌套 `<menu>` 实现子菜单。在 Activity 中重写 `onCreateOptionsMenu` 加载菜单并 `return true`；重写 `onOptionsItemSelected` 监听点击，实现字号调整、颜色调整以及普通项的 Toast 提示。

#### 2. 效果

<img width="558" height="318" alt="image" src="https://github.com/user-attachments/assets/5a5790c7-aff6-4555-bf8d-541ce92e0e90" />


---

### 实验 4：创建上下文操作模式（ActionMode）的上下文菜单

#### 1. 实现思路

调用 `listView.setChoiceMode(ListView.CHOICE_MODE_MULTIPLE_MODAL)` 开启多选模式。实现 `MultiChoiceModeListener`，在 `onItemCheckedStateChanged` 中动态更新顶部标题，并通过重写 Adapter 的 `getView` 实现选中变色。通过倒序遍历和 `listView.post` 避免删除时越界和退出死循环

#### 2. 效果

<img width="560" height="538" alt="image" src="https://github.com/user-attachments/assets/3d624ffc-2629-438d-a751-49bf2a2d8a83" />

---

### 实验 5：使用 RecyclerView 实现列表视图效果

#### 1. 实现思路

配置 `LinearLayoutManager`，编写自定义 `AnimalAdapter` 继承 `RecyclerView.Adapter`。重写 `onCreateViewHolder` 加载布局，`onBindViewHolder` 绑定数据并利用 `getBindingAdapterPosition` 设置点击防错位。新增数据时调用 `notifyItemInserted` 实现局部刷新

#### 2. 效果

<img width="578" height="1270" alt="image" src="https://github.com/user-attachments/assets/e799905a-3d78-48e3-b021-453a61c63c43" />


---


## 四、结论

通过本次实验，掌握了 ListView + SimpleAdapter、自定义 AlertDialog、XML 菜单、ActionMode 上下文菜单以及 RecyclerView + Adapter + ViewHolder 的用法，理解了列表数据绑定、菜单事件处理和列表项状态更新的基本流程。
