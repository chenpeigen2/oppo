package com.android.systemui.statusbar.pipeline.shared.ui.viewmodel;

import _COROUTINE.CoroutineDebuggingKt$$ExternalSyntheticOutline0;
import com.android.systemui.R;
import com.android.systemui.common.shared.model.ContentDescription;
import com.android.systemui.common.shared.model.Text;
import com.android.systemui.plugins.qs.QSTile;
import com.android.systemui.qs.tileimpl.QSTileImpl;
import com.android.systemui.statusbar.pipeline.shared.ui.model.InternetTileModel;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
final class InternetTileViewModel$notConnectedFlow$1 extends SuspendLambda implements Function3 {
    /* synthetic */ boolean Z$0;
    /* synthetic */ boolean Z$1;
    int label;
    final /* synthetic */ InternetTileViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InternetTileViewModel$notConnectedFlow$1(InternetTileViewModel internetTileViewModel, Continuation continuation) {
        super(3, continuation);
        this.this$0 = internetTileViewModel;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        boolean zBooleanValue2 = ((Boolean) obj2).booleanValue();
        InternetTileViewModel$notConnectedFlow$1 internetTileViewModel$notConnectedFlow$1 = new InternetTileViewModel$notConnectedFlow$1(this.this$0, (Continuation) obj3);
        internetTileViewModel$notConnectedFlow$1.Z$0 = zBooleanValue;
        internetTileViewModel$notConnectedFlow$1.Z$1 = zBooleanValue2;
        return internetTileViewModel$notConnectedFlow$1.invokeSuspend(Unit.INSTANCE);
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
            return new InternetTileModel.Inactive(string, (Text.Resource) null, (Integer) null, QSTileImpl.ResourceIcon.get(R.drawable.ic_qs_no_internet_unavailable), new ContentDescription.Loaded(string), 6);
        }
        if (!z) {
            return InternetTileViewModel.Companion.getNOT_CONNECTED_NETWORKS_UNAVAILABLE();
        }
        String string2 = this.this$0.context.getString(R.string.quick_settings_networks_available);
        return new InternetTileModel.Inactive(string2, (Text.Resource) null, Boxing.boxInt(R.drawable.ic_qs_no_internet_available), (QSTile.Icon) null, new ContentDescription.Loaded(CoroutineDebuggingKt$$ExternalSyntheticOutline0.m(this.this$0.internetLabel, ",", string2)), 10);
    }
}
