package com.oplus.sysuiinlineview.utils;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class SysUiInlineConstants {
    public static final String ACTION_SYS_UI_INLINE_SERVICE = "oplus.inlineui.action.SYS_INLINE_UI";
    public static final SysUiInlineConstants INSTANCE = new SysUiInlineConstants();
    private static final String[] REQUIRED_PERMISSIONS = {"oplus.permission.OPLUS_COMPONENT_SAFE"};

    public final String[] getREQUIRED_PERMISSIONS$SystemUiInlineView_release() {
        return REQUIRED_PERMISSIONS;
    }
}
