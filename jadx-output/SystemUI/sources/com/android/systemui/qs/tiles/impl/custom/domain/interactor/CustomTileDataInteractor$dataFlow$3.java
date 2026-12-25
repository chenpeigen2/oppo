package com.android.systemui.qs.tiles.impl.custom.domain.interactor;

import android.content.ComponentName;
import android.graphics.drawable.Icon;
import android.os.UserHandle;
import android.service.quicksettings.Tile;
import com.android.systemui.qs.tiles.impl.custom.data.model.CustomTileDefaults;
import com.android.systemui.qs.tiles.impl.custom.domain.model.CustomTileDataModel;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function5;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
final class CustomTileDataInteractor$dataFlow$3 extends SuspendLambda implements Function5 {
    final /* synthetic */ UserHandle $user;
    /* synthetic */ int I$0;
    /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    boolean Z$0;
    int label;
    final /* synthetic */ CustomTileDataInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CustomTileDataInteractor$dataFlow$3(UserHandle userHandle, CustomTileDataInteractor customTileDataInteractor, Continuation continuation) {
        super(5, continuation);
        this.this$0 = customTileDataInteractor;
        this.$user = userHandle;
    }

    @Override // kotlin.jvm.functions.Function5
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        int iIntValue = ((Number) obj2).intValue();
        CustomTileDataInteractor customTileDataInteractor = this.this$0;
        CustomTileDataInteractor$dataFlow$3 customTileDataInteractor$dataFlow$3 = new CustomTileDataInteractor$dataFlow$3(this.$user, customTileDataInteractor, (Continuation) obj5);
        customTileDataInteractor$dataFlow$3.I$0 = iIntValue;
        customTileDataInteractor$dataFlow$3.L$0 = (Tile) obj3;
        customTileDataInteractor$dataFlow$3.L$1 = (CustomTileDefaults.Result) obj4;
        return customTileDataInteractor$dataFlow$3.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Icon icon;
        CharSequence charSequence;
        boolean z;
        ComponentName componentName;
        int i = this.I$0;
        Tile tile = (Tile) this.L$0;
        CustomTileDefaults.Result result = (CustomTileDefaults.Result) this.L$1;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            ComponentName componentName2 = this.this$0.tileSpec.getComponentName();
            boolean zHasPendingBind = this.this$0.serviceInteractor.hasPendingBind();
            CharSequence label = result.getLabel();
            Icon icon2 = result.getIcon();
            CustomTileInteractor customTileInteractor = this.this$0.customTileInteractor;
            this.L$0 = tile;
            this.L$1 = SpillingKt.nullOutSpilledVariable(result);
            this.L$2 = componentName2;
            this.L$3 = label;
            this.L$4 = icon2;
            this.I$0 = i;
            this.Z$0 = zHasPendingBind;
            this.label = 1;
            Object objIsTileToggleable = customTileInteractor.isTileToggleable(this);
            if (objIsTileToggleable == coroutine_suspended) {
                return coroutine_suspended;
            }
            icon = icon2;
            charSequence = label;
            z = zHasPendingBind;
            componentName = componentName2;
            obj = objIsTileToggleable;
        } else {
            if (i2 != 1) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            boolean z2 = this.Z$0;
            Icon icon3 = (Icon) this.L$4;
            CharSequence charSequence2 = (CharSequence) this.L$3;
            ComponentName componentName3 = (ComponentName) this.L$2;
            ResultKt.throwOnFailure(obj);
            z = z2;
            icon = icon3;
            charSequence = charSequence2;
            componentName = componentName3;
        }
        return new CustomTileDataModel(this.$user, componentName, tile, ((Boolean) obj).booleanValue(), i, z, charSequence, icon);
    }
}
