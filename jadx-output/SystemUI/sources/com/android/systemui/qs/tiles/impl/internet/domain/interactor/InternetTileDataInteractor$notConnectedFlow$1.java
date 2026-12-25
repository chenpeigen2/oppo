package com.android.systemui.qs.tiles.impl.internet.domain.interactor;

import _COROUTINE.CoroutineDebuggingKt$$ExternalSyntheticOutline0;
import com.android.systemui.R;
import com.android.systemui.common.shared.model.ContentDescription;
import com.android.systemui.common.shared.model.Text;
import com.android.systemui.qs.tiles.impl.internet.domain.model.InternetTileModel;
import com.android.systemui.statusbar.pipeline.shared.ui.model.InternetTileIconModel;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
final class InternetTileDataInteractor$notConnectedFlow$1 extends SuspendLambda implements Function3 {
    /* synthetic */ boolean Z$0;
    /* synthetic */ boolean Z$1;
    int label;
    final /* synthetic */ InternetTileDataInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InternetTileDataInteractor$notConnectedFlow$1(InternetTileDataInteractor internetTileDataInteractor, Continuation continuation) {
        super(3, continuation);
        this.this$0 = internetTileDataInteractor;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        boolean zBooleanValue2 = ((Boolean) obj2).booleanValue();
        InternetTileDataInteractor$notConnectedFlow$1 internetTileDataInteractor$notConnectedFlow$1 = new InternetTileDataInteractor$notConnectedFlow$1(this.this$0, (Continuation) obj3);
        internetTileDataInteractor$notConnectedFlow$1.Z$0 = zBooleanValue;
        internetTileDataInteractor$notConnectedFlow$1.Z$1 = zBooleanValue2;
        return internetTileDataInteractor$notConnectedFlow$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean z = this.Z$0;
        boolean z2 = this.Z$1;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.throwOnFailure(obj);
        if (z2) {
            String string = this.this$0.context.getString(R.string.status_bar_airplane);
            return new InternetTileModel.Inactive(string, (Text.Resource) null, new InternetTileIconModel.ResourceId(R.drawable.ic_qs_no_internet_unavailable), new ContentDescription.Loaded(string), 2);
        }
        if (!z) {
            return InternetTileDataInteractor.Companion.getNOT_CONNECTED_NETWORKS_UNAVAILABLE();
        }
        String string2 = this.this$0.context.getString(R.string.quick_settings_networks_available);
        return new InternetTileModel.Inactive(string2, (Text.Resource) null, new InternetTileIconModel.ResourceId(R.drawable.ic_qs_no_internet_available), new ContentDescription.Loaded(CoroutineDebuggingKt$$ExternalSyntheticOutline0.m(this.this$0.internetLabel, ",", string2)), 2);
    }
}
