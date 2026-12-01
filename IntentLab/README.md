# Android Intent 实验报告

---

## 一、 实验目的

1. 掌握 Android 中 Intent（显式/隐式）的基本概念与使用方式。
2. 理解 Activity 之间的跳转及数据返回机制。
3. 掌握使用 Activity Result API 调用系统内置组件（如照片选择器）的方法。
4. 理解 Android 11+ 的包可见性机制（Package Visibility），并能正确处理隐式 Intent 调用时的异常情况。

---

## 二、 实验环境

*   **开发工具**：Android Studio
*   **开发语言**：Java
*   **运行环境**：Android 模拟器 / 真机（API 30+）

---

## 三、 实验内容与实现思路

### 实验一：Photo Picker 图片选择与预览

**1. 实现思路**
本实验旨在通过调用系统内置的照片选择器获取图片，并在应用内进行预览。
*   **界面搭建**：使用 LinearLayout 垂直布局，上方放置一个 ImageView 用于展示图片，下方放置一个 Button 用于触发选择操作。
*   **API 选择**：采用 Android 官方推荐的 Activity Result API。相较于传统的 startActivityForResult，该 API 更加解耦且安全。
*   **核心机制**：通过 registerForActivityResult 注册一个 ActivityResultLauncher。使用 ActivityResultContracts.PickVisualMedia 契约，通过 pickMedia.launch() 启动系统照片选择器，并在回调中接收图片的 Uri，最后通过 imageView.setImageURI(uri) 展示图片。整个过程无需额外申请存储权限，符合隐私保护机制。

**2. 核心代码**

    // 声明并注册照片选择器
    private final ActivityResultLauncher<PickVisualMediaRequest> pickMedia =
            registerForActivityResult(new ActivityResultContracts.PickVisualMedia(), uri -> {
                if (uri != null) {
                    imageView.setImageURI(uri); // 成功获取 Uri 后显示图片
                }
            });

    // 按钮点击触发
    btnPick.setOnClickListener(v -> {
        pickMedia.launch(new PickVisualMediaRequest.Builder()
                .setMediaType(ActivityResultContracts.PickVisualMedia.ImageOnly.INSTANCE)
                .build());
    });

运行展示：

<img width="594" height="200" alt="image" src="https://github.com/user-attachments/assets/a86063ee-f719-4225-a6ac-e4addc243649" />

<img width="614" height="582" alt="屏幕截图 2026-12-01 095120" src="https://github.com/user-attachments/assets/61a0e3a5-0505-420b-82bb-9b6a2de243f5" />



---

### 实验二：使用隐式 Intent 调用系统应用

**1. 实现思路**
本实验旨在通过隐式 Intent，不指定具体目标组件，而是通过 Action 和 Data 描述操作，交由系统匹配并启动相应的第三方应用。
*   **界面搭建**：使用 ScrollView 包裹 LinearLayout，放置 7 个按钮分别对应不同功能。
*   **隐式 Intent 构造**：
    *   **打开网页**：ACTION_VIEW + https 协议。
    *   **打开拨号**：ACTION_DIAL + tel 协议（只跳转，不拨出）。
    *   **编辑短信**：ACTION_SENDTO + smsto 协议，通过 putExtra 预填内容。
    *   **打开地图**：ACTION_VIEW + geo 协议，使用 Uri.encode 处理中文地址。
    *   **编辑邮件**：ACTION_SENDTO + mailto 协议，预填主题与正文。
    *   **分享文本**：ACTION_SEND + text/plain 类型，使用 Intent.createChooser 强制弹出应用选择面板。
    *   **系统设置**：Settings.ACTION_SETTINGS。
*   **异常处理与兼容性**：调起系统应用时需处理 ActivityNotFoundException。由于 Android 11 (API 30) 引入了包可见性限制，直接调用 intent.resolveActivity() 会失效。需在 AndroidManifest.xml 中添加 queries 声明，或使用 try-catch 捕获异常。

**2. 核心代码**

（1）以“打开网页”为例的点击事件：

    // 打开网页
    findViewById(R.id.btnWeb).setOnClickListener(v ->
            safeStart(new Intent(Intent.ACTION_VIEW, Uri.parse("https://www.fjnu.edu.cn"))));


（2）兼容 Android 11+ 的安全启动方法：

    private void safeStart(Intent intent) {
        try {
            startActivity(intent);
        } catch (android.content.ActivityNotFoundException e) {
            Toast.makeText(this, "未找到可以处理该操作的应用", Toast.LENGTH_SHORT).show();
        }
    }

（3）AndroidManifest.xml 中的包可见性声明（解决提示问题）：

    <queries>
        <intent>
            <action android:name="android.intent.action.VIEW" />
            <data android:scheme="https" />
        </intent>
        <intent>
            <action android:name="android.intent.action.DIAL" />
        </intent>
        <intent>
            <action android:name="android.intent.action.SENDTO" />
            <data android:scheme="smsto" />
        </intent>
    </queries>


运行展示：

<img width="628" height="666" alt="image" src="https://github.com/user-attachments/assets/201b3e59-96ec-4cdb-aa75-2b7a23d15feb" />


---


## 四、 实验总结

通过本次实验，我不仅掌握了 Android 中显式 Intent 和隐式 Intent 的基本用法，还深入理解了跨应用调用的运作机制。
1. **Activity Result API** 极大地简化了跨界面获取结果的操作，且无需申请敏感权限，是未来的主流趋势。
2. 对于隐式 Intent，需要严格遵循 Action、Data (Uri) 和 MIME Type 的规范组合。不同的系统应用（如地图、短信、邮件）对 Uri 协议有各自的约定。
3. **兼容性问题**：在开发过程中遇到了 Android 11+ 的包可见性限制。通过添加 queries 声明，顺利解决了问题。
