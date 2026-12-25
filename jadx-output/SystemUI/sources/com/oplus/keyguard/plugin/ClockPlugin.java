package com.oplus.keyguard.plugin;

import android.graphics.Bitmap;
import android.graphics.Rect;
import android.os.Bundle;
import androidx.core.app.NotificationCompat$Builder$$ExternalSyntheticOutline0;
import com.oplus.keyguard.IOplusStyleClockEditCallback;
import com.oplus.keyguard.IOplusStyleKeyguardClock;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class ClockPlugin extends AbstractSubPlugin implements IOplusStyleKeyguardClock {
    private final CopyOnWriteArrayList<IOplusStyleClockEditCallback> editCallbacks = new CopyOnWriteArrayList<>();

    public final void applyDynamicDepthVideo(boolean z) {
        Bundle bundle = new Bundle();
        bundle.putBoolean("isShowDynamicDepthVideo", z);
        sendCommand("applyDynamicDepthVideo", bundle);
    }

    @Override // com.oplus.keyguard.IOplusStyleKeyguardClock, com.oplus.keyguard.IOplusStyleClock
    public Rect getClockVisibleRect(Bundle bundle) {
        Bundle bundleSendCommand = sendCommand("getClockVisibleRect", bundle);
        if (bundleSendCommand != null) {
            return (Rect) bundleSendCommand.getParcelable("visibleRect", Rect.class);
        }
        return null;
    }

    @Override // com.oplus.keyguard.IOplusStyleKeyguardClock, com.oplus.keyguard.IOplusStyleClock
    public String getDumpMessage(String[] strArr) {
        Bundle bundle = new Bundle();
        bundle.putStringArray("args", strArr);
        Bundle bundleSendCommand = sendCommand("getDumpMessage", bundle);
        if (bundleSendCommand != null) {
            return bundleSendCommand.getString("dumpMessage");
        }
        return null;
    }

    public final Bundle getOneShotColorConfig(Bundle bundle) {
        Bundle bundleSendCommand = sendCommand("getOneShotColorConfig", bundle);
        Bundle bundle2 = bundleSendCommand != null ? bundleSendCommand.getBundle("oneShotColorConfig") : null;
        return bundle2 == null ? new Bundle() : bundle2;
    }

    @Override // com.oplus.keyguard.plugin.AbstractSubPlugin
    public Bundle interceptPluginCallback(String str, Bundle bundle) {
        if (!Intrinsics.areEqual(str, "onStyleDataEdited")) {
            return null;
        }
        Iterator<T> it = this.editCallbacks.iterator();
        if (it.hasNext()) {
            throw NotificationCompat$Builder$$ExternalSyntheticOutline0.m(it);
        }
        return null;
    }

    public final void onHdrStateChanged(boolean z) {
        Bundle bundle = new Bundle();
        bundle.putBoolean("isHdrEnable", z);
        sendCommand("onHdrStateChanged", bundle);
    }

    @Override // com.oplus.keyguard.IOplusStyleKeyguardClock, com.oplus.keyguard.IOplusStyleClock
    public void registerEditCallback(IOplusStyleClockEditCallback iOplusStyleClockEditCallback) {
        if (this.editCallbacks.contains(iOplusStyleClockEditCallback)) {
            return;
        }
        this.editCallbacks.add(iOplusStyleClockEditCallback);
    }

    @Override // com.oplus.keyguard.IOplusStyleKeyguardClock, com.oplus.keyguard.IOplusStyleClock
    public void setAodEnableEnergySaving(boolean z) {
        Bundle bundle = new Bundle();
        bundle.putBoolean("aodEnableEnergySaving", z);
        sendCommand("setAodEnableEnergySaving", bundle);
    }

    @Override // com.oplus.keyguard.IOplusStyleKeyguardClock, com.oplus.keyguard.IOplusStyleClock
    public void setAodStyleType(int i) {
        Bundle bundle = new Bundle();
        bundle.putInt("aodStyleType", i);
        sendCommand("setAodStyleType", bundle);
    }

    @Override // com.oplus.keyguard.IOplusStyleKeyguardClock, com.oplus.keyguard.IOplusStyleClock
    public void setDualClockEnable(boolean z) {
        Bundle bundle = new Bundle();
        bundle.putBoolean("isDualClockEnable", z);
        sendCommand("setDualClockEnable", bundle);
    }

    @Override // com.oplus.keyguard.IOplusStyleKeyguardClock
    public void setFestivalWallpaperEnable(boolean z) {
        Bundle bundle = new Bundle();
        bundle.putBoolean("festivalWallpaperEnable", z);
        sendCommand("setFestivalWallpaperEnable", bundle);
    }

    @Override // com.oplus.keyguard.IOplusStyleKeyguardClock, com.oplus.keyguard.IOplusStyleClock
    public void setFont(String str) {
        Bundle bundle = new Bundle();
        bundle.putString("fontFamily", str);
        sendCommand("setFont", bundle);
    }

    @Override // com.oplus.keyguard.IOplusStyleKeyguardClock, com.oplus.keyguard.IOplusStyleClock
    public void setKgdUnlockToAodClockAnimEnabled(boolean z) {
        Bundle bundle = new Bundle();
        bundle.putBoolean("isKgdUnlockToAodClockAnimEnabled", z);
        sendCommand("setKgdUnlockToAodClockAnimEnabled", bundle);
    }

    public final void setOneShotColorConfig(Bundle bundle) {
        sendCommand("setOneShotColorConfig", bundle);
    }

    @Override // com.oplus.keyguard.IOplusStyleKeyguardClock, com.oplus.keyguard.IOplusStyleClock
    public void setOneShotProgress(float f) {
        Bundle bundle = new Bundle();
        bundle.putFloat("oneShotProgress", f);
        sendCommand("setOneShotProgress", bundle);
    }

    public final void setOneShotState(Bundle bundle) {
        if (bundle == null) {
            bundle = new Bundle();
        }
        sendCommand("setOneShotState", bundle);
    }

    public final void setPeerStyleData(Bundle bundle) {
        if (bundle == null) {
            bundle = new Bundle();
        }
        sendCommand("setPeerStyleData", bundle);
    }

    public final void setPeerWallpaperBitmap(Bundle bundle) {
        if (bundle == null) {
            bundle = new Bundle();
        }
        bundle.putBoolean("isCacheCommand", false);
        sendCommand("setPeerWallpaperBitmap", bundle);
    }

    @Override // com.oplus.keyguard.IOplusStyleKeyguardClock
    public void setPictorialAutoPlayEnable(boolean z) {
        Bundle bundle = new Bundle();
        bundle.putBoolean("pictorialAutoPlayEnable", z);
        sendCommand("setPictorialAutoPlayEnable", bundle);
    }

    public final void setTextClockDragEnabled(boolean z) {
        Bundle bundle = new Bundle();
        bundle.putBoolean("textClockDragEnabled", z);
        sendCommand("setTextClockDragEnabled", bundle);
    }

    @Override // com.oplus.keyguard.IOplusStyleKeyguardClock, com.oplus.keyguard.IOplusStyleClock
    public void setTextPng(ArrayList<Bitmap> arrayList) {
        Bundle bundle = new Bundle();
        bundle.putParcelableArrayList("textPngs", arrayList);
        sendCommand("setTextPng", bundle);
    }

    @Override // com.oplus.keyguard.IOplusStyleKeyguardClock, com.oplus.keyguard.IOplusStyleClock
    public void setTime(long j) {
        Bundle bundle = new Bundle();
        bundle.putLong("time", j);
        sendCommand("setTime", bundle);
    }

    public void setWallpaperDepthSceneryHidden(boolean z) {
        Bundle bundle = new Bundle();
        bundle.putBoolean("isWallpaperDepthSceneryHidden", z);
        sendCommand("setWallpaperDepthSceneryHidden", bundle);
    }

    @Override // com.oplus.keyguard.IOplusStyleKeyguardClock, com.oplus.keyguard.IOplusStyleClock
    public void unregisterEditCallback(IOplusStyleClockEditCallback iOplusStyleClockEditCallback) {
        this.editCallbacks.remove(iOplusStyleClockEditCallback);
    }
}
