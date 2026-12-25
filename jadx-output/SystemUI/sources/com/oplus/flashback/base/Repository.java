package com.oplus.flashback.base;

import java.util.ArrayList;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class Repository {
    public static final String BUTTON_LAYOUT_CREATE = "创建布局";
    public static final String BUTTON_LAYOUT_SELECT = "选择布局";
    public static final String FUNC_APPLY_VIEW_ACTION = "action";
    public static final String FUNC_DESTROY = "destroy";
    public static final String FUNC_GET_VIEW_STATE = "state";
    public static final String FUNC_SET_RETURN_ACTIVITY = "activity";
    public static final Repository INSTANCE = new Repository();
    public static final String FUNC_ADDVIEWS = "addViews";
    public static final String FUNC_SHOWVIEWS = "showViews";
    public static final String FUNC_HIDEVIEWS = "hideViews";
    public static final String FUNC_REQUEST_FOCUS = "focus";
    private static final ArrayList<String> functionNameList = CollectionsKt__CollectionsKt.arrayListOf(FUNC_ADDVIEWS, FUNC_SHOWVIEWS, FUNC_HIDEVIEWS, "destroy", "activity", "action", "state", FUNC_REQUEST_FOCUS);
    public static final String LAYOUT_NAME_SIMPLE = "简单布局";
    public static final String LAYOUT_NAME_DEFAULT = "默认布局";
    public static final String LAYOUT_NAME_BUTTON = "按钮布局";
    public static final String LAYOUT_NAME_BUTTON_TWO = "双按钮布局";
    public static final String LAYOUT_NAME_IMAGE_BUTTON_TWO = "双图片按钮布局";
    public static final String LAYOUT_NAME_IMAGE_BUTTON_THREE = "多图片按钮布局";
    public static final String LAYOUT_NAME_MEDIA = "媒体布局";
    public static final String LAYOUT_NAME_MEDIA_BUTTON = "媒体按钮布局";
    public static final String LAYOUT_NAME_MEDIA_IMAGE = "媒体图片按钮布局";
    private static final String[] layoutList = {LAYOUT_NAME_SIMPLE, LAYOUT_NAME_DEFAULT, LAYOUT_NAME_BUTTON, LAYOUT_NAME_BUTTON_TWO, LAYOUT_NAME_IMAGE_BUTTON_TWO, LAYOUT_NAME_IMAGE_BUTTON_THREE, LAYOUT_NAME_MEDIA, LAYOUT_NAME_MEDIA_BUTTON, LAYOUT_NAME_MEDIA_IMAGE};
    public static final String COLOR_RED = "红色";
    public static final String COLOR_BLUE = "蓝色";
    public static final String COLOR_BLACK = "黑色";
    private static final String[] colorList = {COLOR_RED, COLOR_BLUE, COLOR_BLACK};
    public static final String OP_UPDATE_SMALL = "更新小图";
    public static final String OP_UPDATE_TITLE = "更新标题";
    public static final String OP_UPDATE_TITLE_COLOR = "更新标题颜色";
    public static final String OP_UPDATE_CONTENT = "更新内容";
    public static final String OP_UPDATE_CONTENT_COLOR = "更新内容颜色";
    public static final String OP_UPDATE_LARGE = "更新大图";
    public static final String OP_UPDATE_BUTTON_LEFT_BG = "更新左按钮背景图";
    public static final String OP_UPDATE_BUTTON_CENTER_BG = "更新中按钮背景图";
    public static final String OP_UPDATE_BUTTON_RIGHT_BG = "更新右按钮背景图";
    public static final String OP_UPDATE_BUTTON_LEFT_COLOR = "更新左按钮颜色";
    public static final String OP_UPDATE_BUTTON_CENTER_COLOR = "更新中按钮颜色";
    public static final String OP_UPDATE_BUTTON_RIGHT_COLOR = "更新右按钮颜色";
    public static final String OP_UPDATE_BUTTON_LEFT_CONTENT = "更新左按钮文字";
    public static final String OP_UPDATE_BUTTON_CENTER_CONTENT = "更新中按钮文字";
    public static final String OP_UPDATE_BUTTON_RIGHT_CONTENT = "更新右按钮文字";
    public static final String OP_UPDATE_BUTTON_LEFT_CONTENT_COLOR = "更新左按钮文字颜色";
    public static final String OP_UPDATE_BUTTON_CENTER_CONTENT_COLOR = "更新中按钮文字颜色";
    public static final String OP_UPDATE_BUTTON_RIGHT_CONTENT_COLOR = "更新右按钮文字颜色";
    public static final String OP_UPDATE_WIN_BACKGROUND_COLOR = "更新闪回窗背景";
    private static final ArrayList<String> viewOpList = CollectionsKt__CollectionsKt.arrayListOf(OP_UPDATE_SMALL, OP_UPDATE_TITLE, OP_UPDATE_TITLE_COLOR, OP_UPDATE_CONTENT, OP_UPDATE_CONTENT_COLOR, OP_UPDATE_LARGE, OP_UPDATE_BUTTON_LEFT_BG, OP_UPDATE_BUTTON_CENTER_BG, OP_UPDATE_BUTTON_RIGHT_BG, OP_UPDATE_BUTTON_LEFT_COLOR, OP_UPDATE_BUTTON_CENTER_COLOR, OP_UPDATE_BUTTON_RIGHT_COLOR, OP_UPDATE_BUTTON_LEFT_CONTENT, OP_UPDATE_BUTTON_CENTER_CONTENT, OP_UPDATE_BUTTON_RIGHT_CONTENT, OP_UPDATE_BUTTON_LEFT_CONTENT_COLOR, OP_UPDATE_BUTTON_CENTER_CONTENT_COLOR, OP_UPDATE_BUTTON_RIGHT_CONTENT_COLOR, OP_UPDATE_WIN_BACKGROUND_COLOR);
    public static final String OP_WIN_SHOW = "显示闪回";
    public static final String OP_WIN_HIDE = "隐藏闪回";
    public static final String OP_WIN_FOCUS = "请求焦点";
    public static final String OP_WIN_DESTROY = "销毁闪回";
    private static final ArrayList<String> windowOpList = CollectionsKt__CollectionsKt.arrayListOf(OP_WIN_SHOW, OP_WIN_HIDE, OP_WIN_FOCUS, OP_WIN_DESTROY);
    public static final String OP_MAIN_SETTINGS = "设置主页";
    public static final String OP_SUPPORT_APP = "支持闪回应用";
    public static final String OP_TEACH_ITEMS = "设置教程";
    public static final String OP_GUIDE = "引导页";
    private static final ArrayList<String> settingsOpList = CollectionsKt__CollectionsKt.arrayListOf(OP_MAIN_SETTINGS, OP_SUPPORT_APP, OP_TEACH_ITEMS, OP_GUIDE);

    public final int getColor(String str) {
        int iHashCode = str.hashCode();
        if (iHashCode == 1038352) {
            return !str.equals(COLOR_RED) ? -16777216 : -65536;
        }
        if (iHashCode == 1087797) {
            return !str.equals(COLOR_BLUE) ? -16777216 : -16776961;
        }
        if (iHashCode != 1293761) {
            return -16777216;
        }
        str.equals(COLOR_BLACK);
        return -16777216;
    }

    public final String[] getColorList() {
        return colorList;
    }

    public final ArrayList<String> getFunctionNameList() {
        return functionNameList;
    }

    public final int getLayoutId(String str) {
        switch (str.hashCode()) {
            case -2030877460:
                return !str.equals(LAYOUT_NAME_MEDIA_IMAGE) ? 0 : 8;
            case -1199551113:
                return !str.equals(LAYOUT_NAME_IMAGE_BUTTON_TWO) ? 0 : 5;
            case -870825490:
                return !str.equals(LAYOUT_NAME_BUTTON_TWO) ? 0 : 3;
            case 442274467:
                return !str.equals(LAYOUT_NAME_MEDIA_BUTTON) ? 0 : 7;
            case 711018846:
                return !str.equals(LAYOUT_NAME_MEDIA) ? 0 : 6;
            case 792638498:
                return !str.equals(LAYOUT_NAME_BUTTON) ? 0 : 2;
            case 963142962:
                str.equals(LAYOUT_NAME_SIMPLE);
                return 0;
            case 1246544745:
                return !str.equals(LAYOUT_NAME_DEFAULT) ? 0 : 1;
            case 1439604805:
                return !str.equals(LAYOUT_NAME_IMAGE_BUTTON_THREE) ? 0 : 4;
            default:
                return 0;
        }
    }

    public final String[] getLayoutList() {
        return layoutList;
    }

    public final String getLayoutName(int i) {
        switch (i) {
            case 0:
                return LAYOUT_NAME_SIMPLE;
            case 1:
                return LAYOUT_NAME_DEFAULT;
            case 2:
                return LAYOUT_NAME_BUTTON;
            case 3:
                return LAYOUT_NAME_BUTTON_TWO;
            case 4:
                return LAYOUT_NAME_IMAGE_BUTTON_THREE;
            case 5:
                return LAYOUT_NAME_IMAGE_BUTTON_TWO;
            case 6:
                return LAYOUT_NAME_MEDIA;
            case 7:
                return LAYOUT_NAME_MEDIA_BUTTON;
            case 8:
                return LAYOUT_NAME_MEDIA_IMAGE;
            default:
                return LAYOUT_NAME_SIMPLE;
        }
    }

    public final ArrayList<String> getSettingsOpList() {
        return settingsOpList;
    }

    public final ArrayList<String> getViewOpList() {
        return viewOpList;
    }

    public final ArrayList<String> getWindowOpList() {
        return windowOpList;
    }
}
