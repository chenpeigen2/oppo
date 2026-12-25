package com.android.systemui.biometrics.ui.viewmodel;

import android.R;
import com.airbnb.lottie.model.KeyPath;
import com.android.systemui.biometrics.shared.model.LottieCallback;
import com.android.systemui.log.table.TableChange;
import java.util.ArrayList;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
final class SideFpsOverlayViewModel$lottieCallbacks$1 extends SuspendLambda implements Function3 {
    int label;
    final /* synthetic */ SideFpsOverlayViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SideFpsOverlayViewModel$lottieCallbacks$1(SideFpsOverlayViewModel sideFpsOverlayViewModel, Continuation continuation) {
        super(3, continuation);
        this.this$0 = sideFpsOverlayViewModel;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        ((Boolean) obj2).booleanValue();
        return new SideFpsOverlayViewModel$lottieCallbacks$1(this.this$0, (Continuation) obj3).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.throwOnFailure(obj);
        ArrayList arrayList = new ArrayList();
        int color = this.this$0.applicationContext.getColor(R.color.profile_badge_2);
        int color2 = this.this$0.applicationContext.getColor(R.color.profile_badge_2);
        int color3 = this.this$0.applicationContext.getColor(R.color.primary_text_default_material_dark);
        arrayList.add(new LottieCallback(new KeyPath(".blue600", TableChange.IS_INITIAL_PREFIX), color));
        arrayList.add(new LottieCallback(new KeyPath(".blue400", TableChange.IS_INITIAL_PREFIX), color2));
        arrayList.add(new LottieCallback(new KeyPath(".black", TableChange.IS_INITIAL_PREFIX), color3));
        return arrayList;
    }
}
