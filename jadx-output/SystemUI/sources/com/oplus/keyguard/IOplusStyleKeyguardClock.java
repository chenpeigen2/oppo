package com.oplus.keyguard;

import android.graphics.Rect;
import android.os.Bundle;
import android.view.View;
import java.util.ArrayList;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface IOplusStyleKeyguardClock extends IOplusStyleClock {
    @Override // com.oplus.keyguard.IOplusStyleClock
    /* synthetic */ Rect getClockVisibleRect(Bundle bundle);

    @Override // com.oplus.keyguard.IOplusStyleClock
    /* synthetic */ String getDumpMessage(String[] strArr);

    @Override // com.oplus.keyguard.IOplusStyleClock, com.oplus.keyguard.IOplusStyleBase
    /* synthetic */ View getView(int i);

    @Override // com.oplus.keyguard.IOplusStyleClock, com.oplus.keyguard.IOplusStyleBase
    /* synthetic */ Bundle onCall(String str, Bundle bundle);

    @Override // com.oplus.keyguard.IOplusStyleClock, com.oplus.keyguard.IOplusStyleBase
    /* synthetic */ void registerCallback(IOplusStyleBaseCallback iOplusStyleBaseCallback);

    @Override // com.oplus.keyguard.IOplusStyleClock
    /* synthetic */ void registerEditCallback(IOplusStyleClockEditCallback iOplusStyleClockEditCallback);

    @Override // com.oplus.keyguard.IOplusStyleClock
    /* synthetic */ void setAodEnableEnergySaving(boolean z);

    @Override // com.oplus.keyguard.IOplusStyleClock
    /* synthetic */ void setAodStyleType(int i);

    @Override // com.oplus.keyguard.IOplusStyleClock
    /* synthetic */ void setDualClockEnable(boolean z);

    void setFestivalWallpaperEnable(boolean z);

    @Override // com.oplus.keyguard.IOplusStyleClock
    /* synthetic */ void setFont(String str);

    @Override // com.oplus.keyguard.IOplusStyleClock
    /* synthetic */ void setKgdUnlockToAodClockAnimEnabled(boolean z);

    @Override // com.oplus.keyguard.IOplusStyleClock
    /* synthetic */ void setOneShotProgress(float f);

    void setPictorialAutoPlayEnable(boolean z);

    @Override // com.oplus.keyguard.IOplusStyleClock
    /* synthetic */ void setTextPng(ArrayList arrayList);

    @Override // com.oplus.keyguard.IOplusStyleClock
    /* synthetic */ void setTime(long j);

    @Override // com.oplus.keyguard.IOplusStyleClock, com.oplus.keyguard.IOplusStyleBase
    /* synthetic */ void unregisterCallback(IOplusStyleBaseCallback iOplusStyleBaseCallback);

    @Override // com.oplus.keyguard.IOplusStyleClock
    /* synthetic */ void unregisterEditCallback(IOplusStyleClockEditCallback iOplusStyleClockEditCallback);
}
