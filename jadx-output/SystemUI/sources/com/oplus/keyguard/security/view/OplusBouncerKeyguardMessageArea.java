package com.oplus.keyguard.security.view;

import android.content.Context;
import android.content.res.ColorStateList;
import android.util.AttributeSet;
import com.android.keyguard.KeyguardMessageArea;
import com.android.systemui.R;
import com.oplus.keyguard.utils.KeyguardUtils;
import com.oplusos.keyguard.utils.KgdLogUtil;
import java.lang.invoke.VarHandle;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class OplusBouncerKeyguardMessageArea extends KeyguardMessageArea {
    public static final Companion Companion = new Companion();
    private static final String TAG = "OplusBouncerKeyguardMessageArea";
    private String highLevelMessage;
    public boolean isErrorMsgShowing;
    private String normalMsg;
    private Runnable showErrorMsgRunnable;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.keyguard.security.view.OplusBouncerKeyguardMessageArea$setMiddleMessage$1, reason: invalid class name */
    /* loaded from: classes8.dex */
    public final class AnonymousClass1 implements Runnable {
        public /* synthetic */ OplusBouncerKeyguardMessageArea this$0;

        @Override // java.lang.Runnable
        public final void run() {
            OplusBouncerKeyguardMessageArea oplusBouncerKeyguardMessageArea = this.this$0;
            oplusBouncerKeyguardMessageArea.isErrorMsgShowing = false;
            String str = oplusBouncerKeyguardMessageArea.normalMsg;
            this.this$0.normalMsg = "";
            this.this$0.setNormalMessage(str, false);
        }
    }

    public OplusBouncerKeyguardMessageArea(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    private final void setHighMessage(String str) {
        if (Intrinsics.areEqual(str, this.highLevelMessage)) {
            return;
        }
        this.highLevelMessage = str;
        setText(str);
    }

    private final void setMiddleMessage(String str) {
        String str2 = this.highLevelMessage;
        if (str2 == null || str2.length() == 0) {
            KgdLogUtil.i(TAG, "setErrorMessage(), errorMessage=" + str);
            setText(str);
            this.isErrorMsgShowing = true;
            if (this.showErrorMsgRunnable == null) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1();
                anonymousClass1.this$0 = this;
                VarHandle.storeStoreFence();
                this.showErrorMsgRunnable = anonymousClass1;
            }
            postDelayed(this.showErrorMsgRunnable, 3000L);
        }
    }

    @Override // com.android.keyguard.KeyguardMessageArea, android.widget.TextView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        KgdLogUtil.i(TAG, "onAttachedToWindow");
        Context contextUpdateDisplayConfiguration$default = KeyguardUtils.Companion.updateDisplayConfiguration$default(KeyguardUtils.Companion, getContext(), false, 6);
        if (contextUpdateDisplayConfiguration$default != null) {
            setTextSize(0, contextUpdateDisplayConfiguration$default.getResources().getDimension(R.dimen.kgd_security_message_text_size));
        }
    }

    @Override // com.android.keyguard.KeyguardMessageArea
    public final void onDensityOrFontScaleChanged() {
    }

    @Override // com.android.keyguard.KeyguardMessageArea
    public void setIsVisible(boolean z) {
        setVisibility(z ? 0 : 4);
    }

    @Override // com.android.keyguard.KeyguardMessageArea, com.android.keyguard.SecurityMessageDisplay
    public /* bridge */ /* synthetic */ void setNextMessageColor(ColorStateList colorStateList) {
        super.setNextMessageColor(colorStateList);
    }

    public final void setNormalMessage(String str, boolean z) {
        String str2 = this.highLevelMessage;
        if (str2 == null || str2.length() == 0 || z) {
            this.highLevelMessage = "";
            if (!Intrinsics.areEqual(str, this.normalMsg) || z) {
                this.normalMsg = str;
                if (this.isErrorMsgShowing) {
                    return;
                }
                KgdLogUtil.i(TAG, "setNormalMessage(), message=" + str + " forceUpdate=" + z);
                setText(this.normalMsg);
            }
        }
    }

    @Override // com.android.keyguard.KeyguardMessageArea
    public void setOplusBouncerMessage(int i, String str, boolean z) {
        if (str == null || str.length() == 0) {
            return;
        }
        if (Intrinsics.areEqual(str, OplusKeyguardSimInputViewController.LINE_BREAKS)) {
            str = "";
        }
        if (i == 0) {
            setHighMessage(str);
        } else if (i == 1) {
            setMiddleMessage(str);
        } else {
            if (i != 2) {
                return;
            }
            setNormalMessage(str, z);
        }
    }

    @Override // com.android.keyguard.KeyguardMessageArea
    public final void update() {
    }

    @Override // com.android.keyguard.KeyguardMessageArea
    public final void updateTextColor() {
    }
}
