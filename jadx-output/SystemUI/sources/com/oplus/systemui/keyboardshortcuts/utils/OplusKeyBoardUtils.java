package com.oplus.systemui.keyboardshortcuts.utils;

import android.content.Context;
import android.content.res.Resources;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import com.android.systemui.R;
import com.android.systemui.statusbar.notification.row.RowInflaterTask$$ExternalSyntheticOutline0;
import com.oplus.systemui.keyboardshortcuts.view.OplusTabletCenterImageSpan;
import com.oplusos.systemui.common.util.LogUtil;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusKeyBoardUtils {
    public static final String CURRENT_KEY = "currentKey";
    public static final OplusKeyBoardUtils INSTANCE = new OplusKeyBoardUtils();
    public static final String SOURCE = "source";
    private static final String TAG = "OplusKeyBoardUtils";
    private static final String WIN_ICON_HOLDER = "*";
    public static boolean mFoldState;
    public static boolean mTaskbarEnable;

    public static final SpannableStringBuilder getKeyboardGuideSpannableStringBuilder(Context context) {
        Object objM10817constructorimpl;
        try {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            String strReplace = StringsKt__StringsJVMKt.replace(context.getResources().getString(R.string.shortcut_button_tips_windows), WIN_ICON_HOLDER, " * ", false);
            spannableStringBuilder.append((CharSequence) new SpannableString(strReplace));
            OplusTabletCenterImageSpan oplusTabletCenterImageSpan = new OplusTabletCenterImageSpan(context, R.drawable.oplus_ic_win_icon);
            int iIndexOf$default = StringsKt__StringsKt.indexOf$default((CharSequence) strReplace, WIN_ICON_HOLDER, 0, false, 6);
            if (iIndexOf$default >= 0) {
                spannableStringBuilder.setSpan(oplusTabletCenterImageSpan, iIndexOf$default, iIndexOf$default + 1, 34);
            }
            objM10817constructorimpl = Result.m10817constructorimpl(spannableStringBuilder);
        } catch (Throwable th) {
            objM10817constructorimpl = Result.m10817constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM10818exceptionOrNullimpl = Result.m10818exceptionOrNullimpl(objM10817constructorimpl);
        if (thM10818exceptionOrNullimpl != null) {
            LogUtil.e$default(LogUtil.TAG_NAVBAR, TAG, RowInflaterTask$$ExternalSyntheticOutline0.m("getKeyboardGuideSpannableStringBuilder error:", thM10818exceptionOrNullimpl), null, 8);
        }
        if (Result.m10818exceptionOrNullimpl(objM10817constructorimpl) != null) {
            objM10817constructorimpl = new SpannableStringBuilder(context.getString(R.string.shortcut_button_tips_windows));
        }
        return (SpannableStringBuilder) objM10817constructorimpl;
    }

    public static final String getKeyboardGuideStrMessage(String str, int i, Context context) throws Resources.NotFoundException {
        if (str != null && str.length() != 0) {
            String string = context.getResources().getString(R.string.keyboard_shortcut_guide_subtitle, str);
            string.getClass();
            return string;
        }
        if (i == 0) {
            String string2 = context.getResources().getString(R.string.keyboard_shortcut_guide_current_use_android);
            string2.getClass();
            return string2;
        }
        if (i != 1) {
            return "";
        }
        String string3 = context.getResources().getString(R.string.keyboard_shortcut_guide_current_use_windows);
        string3.getClass();
        return string3;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0020  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final boolean isFoldOpenNavBar(android.content.Context r6) {
        /*
            com.oplusos.systemui.common.feature.FeatureOption r0 = com.oplusos.systemui.common.feature.FeatureOption.INSTANCE
            r0.getClass()
            boolean r0 = com.oplusos.systemui.common.feature.FeatureOption.isSupportNavBarButtonsPosition()
            r1 = 0
            if (r0 == 0) goto L57
            com.oplus.systemui.navigationbar.observer.TaskbarSettingsOberver r0 = com.oplus.systemui.navigationbar.observer.TaskbarSettingsOberver.INSTANCE
            int r0 = r0.getTaskbarEnable()
            r2 = 1
            if (r2 != r0) goto L20
            com.oplusos.systemui.common.feature.NavBarFeatureOption r0 = com.oplusos.systemui.common.feature.NavBarFeatureOption.INSTANCE
            r0.getClass()
            boolean r0 = com.oplusos.systemui.common.feature.NavBarFeatureOption.sIsSupportTaskbar
            if (r0 == 0) goto L20
            r0 = r2
            goto L21
        L20:
            r0 = r1
        L21:
            com.oplus.systemui.keyboardshortcuts.utils.OplusKeyBoardUtils.mTaskbarEnable = r0
            if (r0 == 0) goto L2e
            com.oplusos.systemui.navigationbar.devicestate.DeviceStateController r6 = com.oplusos.systemui.navigationbar.devicestate.DeviceStateController.getInstance()
            boolean r6 = r6.isOpenOrHalfOpen()
            goto L36
        L2e:
            android.content.res.Resources r6 = r6.getResources()
            boolean r6 = com.oplusos.systemui.common.utils.DeviceUtil.shouldUseLargeFoldConfig(r6)
        L36:
            com.oplus.systemui.keyboardshortcuts.utils.OplusKeyBoardUtils.mFoldState = r6
            boolean r0 = com.oplus.systemui.keyboardshortcuts.utils.OplusKeyBoardUtils.mTaskbarEnable
            java.lang.String r3 = "isFoldOpenNavBar taskbarEnable="
            java.lang.String r4 = ",foldState="
            java.lang.String r6 = com.android.compose.nestedscroll.PriorityNestedScrollConnection$$ExternalSyntheticOutline0.m(r3, r4, r0, r6)
            r0 = 0
            r3 = 8
            java.lang.String r4 = "NavBar"
            java.lang.String r5 = "OplusKeyBoardUtils"
            com.oplusos.systemui.common.util.LogUtil.i$default(r4, r5, r6, r0, r3)
            boolean r6 = com.oplus.systemui.keyboardshortcuts.utils.OplusKeyBoardUtils.mFoldState
            if (r6 != 0) goto L56
            boolean r6 = com.oplusos.systemui.common.feature.FeatureOption.isTablet()
            if (r6 == 0) goto L57
        L56:
            return r2
        L57:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.keyboardshortcuts.utils.OplusKeyBoardUtils.isFoldOpenNavBar(android.content.Context):boolean");
    }
}
