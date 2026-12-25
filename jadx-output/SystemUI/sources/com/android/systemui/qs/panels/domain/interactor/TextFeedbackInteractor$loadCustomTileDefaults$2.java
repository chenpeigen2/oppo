package com.android.systemui.qs.panels.domain.interactor;

import android.content.ComponentName;
import android.content.pm.PackageManager;
import android.content.pm.ServiceInfo;
import android.graphics.drawable.Drawable;
import com.android.systemui.common.shared.model.ContentDescription;
import com.android.systemui.common.shared.model.Icon;
import com.android.systemui.qs.panels.domain.model.TextFeedbackModel;
import java.util.Iterator;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
final class TextFeedbackInteractor$loadCustomTileDefaults$2 extends SuspendLambda implements Function2 {
    final /* synthetic */ ComponentName $componentName;
    int label;
    final /* synthetic */ TextFeedbackInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TextFeedbackInteractor$loadCustomTileDefaults$2(TextFeedbackInteractor textFeedbackInteractor, ComponentName componentName, Continuation continuation) {
        super(2, continuation);
        this.this$0 = textFeedbackInteractor;
        this.$componentName = componentName;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new TextFeedbackInteractor$loadCustomTileDefaults$2(this.this$0, this.$componentName, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((TextFeedbackInteractor$loadCustomTileDefaults$2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object next;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.throwOnFailure(obj);
        List<ServiceInfo> installedTilesServiceInfos = this.this$0.installedTilesComponentRepository.getInstalledTilesServiceInfos(this.this$0.userTracker.getUserId());
        ComponentName componentName = this.$componentName;
        Iterator<T> it = installedTilesServiceInfos.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (Intrinsics.areEqual(((ServiceInfo) next).getComponentName(), componentName)) {
                break;
            }
        }
        ServiceInfo serviceInfo = (ServiceInfo) next;
        if (serviceInfo == null) {
            return TextFeedbackModel.NoFeedback.INSTANCE;
        }
        PackageManager packageManager = this.this$0.userTracker.getUserContext().getPackageManager();
        CharSequence charSequenceLoadLabel = serviceInfo.loadLabel(packageManager);
        Drawable drawableLoadIcon = serviceInfo.loadIcon(packageManager);
        return drawableLoadIcon == null ? TextFeedbackModel.NoFeedback.INSTANCE : new TextFeedbackModel.LoadedTextFeedback(charSequenceLoadLabel.toString(), new Icon.Loaded(drawableLoadIcon, (ContentDescription) null, (Integer) null, 12));
    }
}
