package com.oplus.systemui.volume.repository;

import android.content.ContentResolver;
import android.database.ContentObserver;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import java.lang.invoke.VarHandle;
import java.util.Iterator;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.channels.ProduceKt;
import kotlinx.coroutines.channels.ProducerScope;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
final class SuperVolumeRepository$settingChanges$1 extends SuspendLambda implements Function2 {
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ SuperVolumeRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SuperVolumeRepository$settingChanges$1(SuperVolumeRepository superVolumeRepository, Continuation continuation) {
        super(2, continuation);
        this.this$0 = superVolumeRepository;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        SuperVolumeRepository$settingChanges$1 superVolumeRepository$settingChanges$1 = new SuperVolumeRepository$settingChanges$1(this.this$0, continuation);
        superVolumeRepository$settingChanges$1.L$0 = obj;
        return superVolumeRepository$settingChanges$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((SuperVolumeRepository$settingChanges$1) create((ProducerScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v2, types: [android.database.ContentObserver, com.oplus.systemui.volume.repository.SuperVolumeRepository$settingChanges$1$observer$1, java.lang.Object] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        final ProducerScope producerScope = (ProducerScope) this.L$0;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            final Handler handler = new Handler(Looper.getMainLooper());
            final SuperVolumeRepository superVolumeRepository = this.this$0;
            ?? r2 = new ContentObserver(handler) { // from class: com.oplus.systemui.volume.repository.SuperVolumeRepository$settingChanges$1$observer$1
                @Override // android.database.ContentObserver
                public final void onChange(boolean z, Uri uri) {
                    BuildersKt.launch$default(superVolumeRepository.repositoryScope, null, null, new SuperVolumeRepository$settingChanges$1$observer$1$onChange$1(producerScope, uri, null), 3);
                }
            };
            ContentResolver contentResolver = this.this$0.context.getContentResolver();
            SuperVolumeRepository superVolumeRepository2 = this.this$0;
            Iterator it = CollectionsKt__CollectionsKt.listOfNotNull((Object[]) new Uri[]{superVolumeRepository2.mMusicSuperVolumeUri, superVolumeRepository2.mAlarmSuperVolumeUri, superVolumeRepository2.mRingSuperVolumeUri, superVolumeRepository2.mNotificationSuperVolumeUri, superVolumeRepository2.mCallSuperVolumeUri, superVolumeRepository2.mCallSuperVolumeSpeakerUri}).iterator();
            while (it.hasNext()) {
                contentResolver.registerContentObserver((Uri) it.next(), false, r2);
            }
            SuperVolumeRepository superVolumeRepository3 = this.this$0;
            SuperVolumeRepository$settingChanges$1$$ExternalSyntheticLambda0 superVolumeRepository$settingChanges$1$$ExternalSyntheticLambda0 = new SuperVolumeRepository$settingChanges$1$$ExternalSyntheticLambda0();
            superVolumeRepository$settingChanges$1$$ExternalSyntheticLambda0.f$0 = superVolumeRepository3;
            superVolumeRepository$settingChanges$1$$ExternalSyntheticLambda0.f$1 = r2;
            VarHandle.storeStoreFence();
            this.L$0 = SpillingKt.nullOutSpilledVariable(producerScope);
            this.L$1 = SpillingKt.nullOutSpilledVariable(r2);
            this.label = 1;
            if (ProduceKt.awaitClose(producerScope, superVolumeRepository$settingChanges$1$$ExternalSyntheticLambda0, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }
}
