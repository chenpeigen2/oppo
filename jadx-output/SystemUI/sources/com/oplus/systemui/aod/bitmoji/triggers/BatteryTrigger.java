package com.oplus.systemui.aod.bitmoji.triggers;

import android.content.Context;
import com.android.systemui.DependencyEx;
import com.android.systemui.statusbar.policy.BatteryController;
import com.android.systemui.statusbar.policy.BatteryControllerImpl;
import com.oplus.systemui.aod.bitmoji.OplusBitmojiManager;
import com.oplus.systemui.aod.bitmoji.triggers.base.CategoryTrigger;
import java.lang.invoke.VarHandle;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class BatteryTrigger extends CategoryTrigger {
    public static final String BATTERY_LOW = "battery_low";
    public static final String CHARGING = "charging";
    public static final Companion Companion = new Companion();
    public static final String TRIGGER_ID = "battery";
    private final BatteryTrigger$mBatteryCallback$1 mBatteryCallback;
    public int mBatteryLevel;
    public boolean mCharging;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public BatteryTrigger(Context context, OplusBitmojiManager oplusBitmojiManager) {
        super(context, oplusBitmojiManager);
        this.mBatteryLevel = -1;
        BatteryTrigger$mBatteryCallback$1 batteryTrigger$mBatteryCallback$1 = new BatteryTrigger$mBatteryCallback$1();
        batteryTrigger$mBatteryCallback$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mBatteryCallback = batteryTrigger$mBatteryCallback$1;
    }

    public static boolean batteryLevelInRange(int i) {
        return i >= 0 && i < 16;
    }

    @Override // com.oplus.systemui.aod.bitmoji.triggers.base.CategoryTrigger
    public String[] getCategories() {
        return new String[]{BATTERY_LOW, CHARGING};
    }

    @Override // com.oplus.systemui.aod.bitmoji.triggers.base.CategoryTrigger
    public String getCurrentCategory() {
        if (this.mCharging) {
            return CHARGING;
        }
        if (batteryLevelInRange(this.mBatteryLevel)) {
            return BATTERY_LOW;
        }
        return null;
    }

    @Override // com.oplus.systemui.aod.bitmoji.triggers.base.Trigger
    public String getMdmLabel() {
        String currentCategory = getCurrentCategory();
        if (Intrinsics.areEqual(currentCategory, CHARGING)) {
            return "battery_charging";
        }
        if (Intrinsics.areEqual(currentCategory, BATTERY_LOW)) {
            return BATTERY_LOW;
        }
        return null;
    }

    @Override // com.oplus.systemui.aod.bitmoji.triggers.base.CategoryTrigger, com.oplus.systemui.aod.bitmoji.triggers.base.Trigger
    public int getPriority() {
        return 4;
    }

    @Override // com.oplus.systemui.aod.bitmoji.triggers.base.Trigger
    public final void init() {
        ((BatteryControllerImpl) ((BatteryController) DependencyEx.sDependency.getDependency(BatteryController.class))).addCallback(this.mBatteryCallback);
    }

    @Override // com.oplus.systemui.aod.bitmoji.triggers.base.Trigger
    public final boolean isActive() {
        return this.mCharging || batteryLevelInRange(this.mBatteryLevel);
    }
}
