package com.android.systemui.statusbar.pipeline.battery.ui.viewmodel;

import android.content.Context;
import com.android.systemui.R;
import com.android.systemui.common.shared.model.ContentDescription;
import com.android.systemui.statusbar.pipeline.battery.domain.interactor.BatteryAttributionModel;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
final class BatteryViewModel$contentDescription$2 extends SuspendLambda implements Function3 {
    final /* synthetic */ Context $context;
    /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    int label;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public abstract /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[BatteryAttributionModel.values().length];
            try {
                BatteryAttributionModel batteryAttributionModel = BatteryAttributionModel.Defend;
                iArr[0] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                BatteryAttributionModel batteryAttributionModel2 = BatteryAttributionModel.Defend;
                iArr[2] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                BatteryAttributionModel batteryAttributionModel3 = BatteryAttributionModel.Defend;
                iArr[1] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                BatteryAttributionModel batteryAttributionModel4 = BatteryAttributionModel.Defend;
                iArr[3] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BatteryViewModel$contentDescription$2(Context context, Continuation continuation) {
        super(3, continuation);
        this.$context = context;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        BatteryViewModel$contentDescription$2 batteryViewModel$contentDescription$2 = new BatteryViewModel$contentDescription$2(this.$context, (Continuation) obj3);
        batteryViewModel$contentDescription$2.L$0 = (BatteryAttributionModel) obj;
        batteryViewModel$contentDescription$2.L$1 = (Integer) obj2;
        return batteryViewModel$contentDescription$2.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        BatteryAttributionModel batteryAttributionModel = (BatteryAttributionModel) this.L$0;
        Integer num = (Integer) this.L$1;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.throwOnFailure(obj);
        int i = batteryAttributionModel == null ? -1 : WhenMappings.$EnumSwitchMapping$0[batteryAttributionModel.ordinal()];
        if (i == 1) {
            return new ContentDescription.Loaded(this.$context.getString(R.string.accessibility_battery_level_charging_paused, num));
        }
        if (i == 2) {
            return new ContentDescription.Loaded(this.$context.getString(R.string.accessibility_battery_level_charging, num));
        }
        if (i == 3) {
            return new ContentDescription.Loaded(this.$context.getString(R.string.accessibility_battery_level_battery_saver_with_percent, num));
        }
        Context context = this.$context;
        return i != 4 ? new ContentDescription.Loaded(context.getString(R.string.accessibility_battery_level, num)) : new ContentDescription.Loaded(context.getString(R.string.accessibility_battery_unknown));
    }
}
