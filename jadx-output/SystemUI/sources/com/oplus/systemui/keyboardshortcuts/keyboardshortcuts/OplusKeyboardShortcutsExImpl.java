package com.oplus.systemui.keyboardshortcuts.keyboardshortcuts;

import android.content.Context;
import android.util.Log;
import android.widget.TextView;
import com.android.systemui.R;
import com.android.systemui.keyboardshortcuts.KeyboardShortcutsEx;
import com.android.systemui.keyguard.KeyguardService$$ExternalSyntheticOutline0;
import com.android.systemui.statusbar.pipeline.mobile.data.MobileInputLogger$$ExternalSyntheticOutline0;
import com.oplus.systemui.keyboardshortcuts.keyboardshortcuts.data.OplusShortcutState;
import com.oplus.systemui.keyboardshortcuts.keyboardshortcuts.data.OplusShortcutStateRepository;
import com.oplus.systemui.keyboardshortcuts.keyboardshortcuts.helper.OplusFlexibleMultiWindowReflectHelper;
import com.oplus.systemui.keyboardshortcuts.keyboardshortcuts.helper.OplusKeyboardShortcutsHelper;
import com.oplus.systemui.navigationbar.observer.OplusKeyboardShortModelObserver;
import com.oplusos.systemui.common.util.LogUtil;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class OplusKeyboardShortcutsExImpl extends KeyboardShortcutsEx {
    public static final Companion Companion = new Companion();
    private static final String TAG = "OplusKeyboardShortcutsExImpl";
    private final Context context;
    private final OplusKeyboardShortcutsHelper keyboardShortcutsHelper;
    public volatile long lastToggleCallTime;
    private final OplusShortcutStateRepository stateRepository;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    public OplusKeyboardShortcutsExImpl(Context context, OplusKeyboardShortcutsHelper oplusKeyboardShortcutsHelper, OplusShortcutStateRepository oplusShortcutStateRepository) {
        this.context = context;
        this.keyboardShortcutsHelper = oplusKeyboardShortcutsHelper;
        this.stateRepository = oplusShortcutStateRepository;
    }

    @Override // com.android.systemui.keyboardshortcuts.KeyboardShortcutsEx
    public final void addKeyboardPoint() {
        this.keyboardShortcutsHelper.addKeyboardUsagePoint(OplusKeyboardShortModelObserver.INSTANCE.getKeyboardShortModel());
    }

    public final OplusKeyboardShortcutsExImpl copy(Context context, OplusKeyboardShortcutsHelper oplusKeyboardShortcutsHelper, OplusShortcutStateRepository oplusShortcutStateRepository) {
        return new OplusKeyboardShortcutsExImpl(context, oplusKeyboardShortcutsHelper, oplusShortcutStateRepository);
    }

    @Override // com.android.systemui.keyboardshortcuts.KeyboardShortcutsEx
    public final void dismissOplusKeyboardShortcuts() {
        this.stateRepository.hide();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OplusKeyboardShortcutsExImpl)) {
            return false;
        }
        OplusKeyboardShortcutsExImpl oplusKeyboardShortcutsExImpl = (OplusKeyboardShortcutsExImpl) obj;
        return Intrinsics.areEqual(this.context, oplusKeyboardShortcutsExImpl.context) && Intrinsics.areEqual(this.keyboardShortcutsHelper, oplusKeyboardShortcutsExImpl.keyboardShortcutsHelper) && Intrinsics.areEqual(this.stateRepository, oplusKeyboardShortcutsExImpl.stateRepository);
    }

    public final int hashCode() {
        return this.stateRepository.hashCode() + ((this.keyboardShortcutsHelper.hashCode() + (this.context.hashCode() * 31)) * 31);
    }

    @Override // com.android.systemui.keyboardshortcuts.KeyboardShortcutsEx
    public final boolean isGoogleKeyboard() {
        int keyboardShortModel = OplusKeyboardShortModelObserver.INSTANCE.getKeyboardShortModel();
        boolean z = keyboardShortModel == 0;
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_KEYBOARD)) {
            Log.d("SystemUi--KeyBoard", MobileInputLogger$$ExternalSyntheticOutline0.m("isGoogleKeyboard: keyboardModel=", keyboardShortModel, ", isGoogle=", "OplusKeyboardShortcutsExImpl-->", z));
        }
        return z;
    }

    @Override // com.android.systemui.keyboardshortcuts.KeyboardShortcutsEx
    public boolean isSplitScreenEnabled(Context context) {
        return OplusFlexibleMultiWindowReflectHelper.INSTANCE.isSplitScreenEnabled(context);
    }

    @Override // com.android.systemui.keyboardshortcuts.KeyboardShortcutsEx
    public boolean isZoomWindowEnabled(Context context) {
        return OplusFlexibleMultiWindowReflectHelper.INSTANCE.isZoomWindowEnabled(context);
    }

    @Override // com.android.systemui.keyboardshortcuts.KeyboardShortcutsEx
    public boolean setCategoryTitleColorForTablet(TextView textView) {
        textView.setTextColor(this.context.getColor(R.color.status_bar_qs_detail_item_summary_color));
        return true;
    }

    @Override // com.android.systemui.keyboardshortcuts.KeyboardShortcutsEx
    public final void showOplusKeyboardShortcuts(int i) {
        addKeyboardPoint();
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_KEYBOARD)) {
            KeyguardService$$ExternalSyntheticOutline0.m(i, "showOplusKeyboardShortcuts: deviceId=", "OplusKeyboardShortcutsExImpl-->", "SystemUi--KeyBoard");
        }
        this.stateRepository.show(i);
    }

    public String toString() {
        return "OplusKeyboardShortcutsExImpl(context=" + this.context + ", keyboardShortcutsHelper=" + this.keyboardShortcutsHelper + ", stateRepository=" + this.stateRepository + ")";
    }

    @Override // com.android.systemui.keyboardshortcuts.KeyboardShortcutsEx
    public final void toggle(int i) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - this.lastToggleCallTime < 500) {
            return;
        }
        this.lastToggleCallTime = jCurrentTimeMillis;
        if (Intrinsics.areEqual(this.stateRepository.getState().getValue(), OplusShortcutState.Inactive.INSTANCE)) {
            showOplusKeyboardShortcuts(i);
        } else {
            dismissOplusKeyboardShortcuts();
        }
    }
}
