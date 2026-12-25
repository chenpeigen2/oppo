package com.android.systemui.statusbar.data.repository;

import android.hardware.biometrics.IBiometricContextListener;
import android.hardware.fingerprint.IUdfpsRefreshRateRequestCallback;
import android.view.WindowInsets;
import androidx.compose.foundation.text.input.TextFieldBuffer$$ExternalSyntheticOutline0;
import com.android.internal.statusbar.LetterboxDetails;
import com.android.internal.view.AppearanceRegion;
import com.android.systemui.statusbar.CommandQueue;
import com.android.systemui.statusbar.data.repository.StatusBarModePerDisplayRepositoryImpl;
import com.oplusos.systemui.common.util.LogUtil;
import kotlin.collections.ArraysKt___ArraysKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class StatusBarModePerDisplayRepositoryImpl$commandQueueCallback$1 implements CommandQueue.Callbacks {
    public /* synthetic */ int $thisDisplayId;
    public /* synthetic */ StatusBarModePerDisplayRepositoryImpl this$0;

    @Override // com.android.systemui.statusbar.CommandQueue.Callbacks
    public final void abortTransient(int i, int i2) {
        if (i != this.$thisDisplayId || (WindowInsets.Type.statusBars() & i2) == 0) {
            return;
        }
        this.this$0._isTransientShown.setValue(Boolean.FALSE);
    }

    @Override // com.android.systemui.statusbar.CommandQueue.Callbacks
    public final void onSystemBarAttributesChanged(int i, int i2, AppearanceRegion[] appearanceRegionArr, boolean z, int i3, int i4, String str, LetterboxDetails[] letterboxDetailsArr) {
        int i5 = this.$thisDisplayId;
        if (i != i5) {
            LogUtil.i$default(LogUtil.TAG_STATUSBAR, "StatusBarModePerDisplayRepository", TextFieldBuffer$$ExternalSyntheticOutline0.m(i, i5, "onSystemBarAttributesChanged->displayId:", ", thisDisplayId:"), null, 8);
        } else {
            this.this$0._originalStatusBarAttributes.setValue(new StatusBarModePerDisplayRepositoryImpl.StatusBarAttributes(i2, ArraysKt___ArraysKt.toList(appearanceRegionArr), z, i4, ArraysKt___ArraysKt.toList(letterboxDetailsArr)));
        }
    }

    @Override // com.android.systemui.statusbar.CommandQueue.Callbacks
    public /* bridge */ /* synthetic */ void setBiometricContextListener(IBiometricContextListener iBiometricContextListener) {
        super.setBiometricContextListener(iBiometricContextListener);
    }

    @Override // com.android.systemui.statusbar.CommandQueue.Callbacks
    public /* bridge */ /* synthetic */ void setQsTiles(String[] strArr) {
        super.setQsTiles(strArr);
    }

    @Override // com.android.systemui.statusbar.CommandQueue.Callbacks
    public /* bridge */ /* synthetic */ void setSplitscreenFocus(boolean z) {
        super.setSplitscreenFocus(z);
    }

    @Override // com.android.systemui.statusbar.CommandQueue.Callbacks
    public /* bridge */ /* synthetic */ void setTopAppHidesStatusBar(boolean z) {
        super.setTopAppHidesStatusBar(z);
    }

    @Override // com.android.systemui.statusbar.CommandQueue.Callbacks
    public /* bridge */ /* synthetic */ void setUdfpsRefreshRateCallback(IUdfpsRefreshRateRequestCallback iUdfpsRefreshRateRequestCallback) {
        super.setUdfpsRefreshRateCallback(iUdfpsRefreshRateRequestCallback);
    }

    @Override // com.android.systemui.statusbar.CommandQueue.Callbacks
    public final void showTransient(int i, int i2, boolean z) {
        if (i != this.$thisDisplayId || (WindowInsets.Type.statusBars() & i2) == 0) {
            return;
        }
        this.this$0._isTransientShown.setValue(Boolean.TRUE);
    }
}
