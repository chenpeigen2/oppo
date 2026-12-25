package com.oplus.systemui.notification.lockscreen.capsule.modle;

import android.view.View;
import com.oplus.systemui.notification.lockscreen.config.CapsuleDebug;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public abstract class CapsuleItemData {
    public static final Companion Companion = new Companion();
    public final boolean animAdd;
    private final View contentView;
    private final String key;
    private final Integer primaryColor = -1;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes8.dex */
    public final class Companion {
    }

    public CapsuleItemData(String str, View view, boolean z) {
        this.key = str;
        this.contentView = view;
        this.animAdd = z;
    }

    public final boolean getAnimAdd() {
        return this.animAdd;
    }

    public int getCardLevel() {
        return -1;
    }

    public final View getContentView() {
        return this.contentView;
    }

    public final String getKey() {
        return this.key;
    }

    public abstract int getOrderPriority();

    public long getPinDuration() {
        Long capsulePinDuration = CapsuleDebug.INSTANCE.getCapsulePinDuration(3000L);
        if (capsulePinDuration != null) {
            return capsulePinDuration.longValue();
        }
        return 3000L;
    }

    public long getPinExtensionDuration() {
        Long capsulePinExtensionDuration = CapsuleDebug.INSTANCE.getCapsulePinExtensionDuration(2000L);
        if (capsulePinExtensionDuration != null) {
            return capsulePinExtensionDuration.longValue();
        }
        return 2000L;
    }

    public Integer getPrimaryColor() {
        return this.primaryColor;
    }
}
