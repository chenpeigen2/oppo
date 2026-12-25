package com.oplus.keyguard.plugin;

import android.graphics.Rect;
import android.os.Bundle;
import com.oplus.keyguard.IOplusStyleWidget;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class WidgetPlugin extends AbstractSubPlugin implements IOplusStyleWidget {
    @Override // com.oplus.keyguard.IOplusStyleWidget
    public int getWidgetRow() {
        Bundle bundleSendCommand = sendCommand("getWidgetRow", null);
        if (bundleSendCommand != null) {
            return bundleSendCommand.getInt("widgetRow", 0);
        }
        return 0;
    }

    @Override // com.oplus.keyguard.IOplusStyleWidget
    public Rect getWidgetsVisibleRect() {
        Bundle bundleSendCommand = sendCommand("getWidgetsVisibleRect", null);
        if (bundleSendCommand != null) {
            return (Rect) bundleSendCommand.getParcelable("visibleRect", Rect.class);
        }
        return null;
    }

    @Override // com.oplus.keyguard.IOplusStyleWidget
    public void setAodStyleType(int i) {
        Bundle bundle = new Bundle();
        bundle.putInt("aodStyleType", i);
        sendCommand("setAodStyleType", bundle);
    }

    @Override // com.oplus.keyguard.IOplusStyleWidget
    public void setDualClockEnable(boolean z) {
        Bundle bundle = new Bundle();
        bundle.putBoolean("isDualClockEnable", z);
        sendCommand("setDualClockEnable", bundle);
    }

    @Override // com.oplus.keyguard.IOplusStyleWidget
    public void setFestivalWallpaperEnable(boolean z) {
        Bundle bundle = new Bundle();
        bundle.putBoolean("festivalWallpaperEnable", z);
        sendCommand("setFestivalWallpaperEnable", bundle);
    }

    @Override // com.oplus.keyguard.IOplusStyleWidget
    public void setPictorialAutoPlayEnable(boolean z) {
        Bundle bundle = new Bundle();
        bundle.putBoolean("pictorialAutoPlayEnable", z);
        sendCommand("setPictorialAutoPlayEnable", bundle);
    }

    @Override // com.oplus.keyguard.IOplusStyleWidget
    public void setSpecialModeNotSupportWidgets(boolean z) {
        Bundle bundle = new Bundle();
        bundle.putBoolean("specialModeWithoutWidgetEnable", z);
        sendCommand("setSpecialModeNotSupportWidgets", bundle);
    }

    @Override // com.oplus.keyguard.IOplusStyleWidget
    public void tryLoadWidgetPlugin(String str) {
        Bundle bundle = new Bundle();
        bundle.putString("loadReason", str);
        sendCommand("tryLoadWidgetPlugin", bundle);
    }
}
