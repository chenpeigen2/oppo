package com.android.systemui.media.remedia.data.repository;

import android.content.pm.PackageManager;
import android.util.Log;
import com.android.systemui.R;
import com.android.systemui.common.shared.model.ContentDescription;
import com.android.systemui.common.shared.model.Icon;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
final class MediaRepositoryImpl$getAltIcon$2 extends SuspendLambda implements Function2 {
    final /* synthetic */ String $packageName;
    final /* synthetic */ int $userId;
    int label;
    final /* synthetic */ MediaRepositoryImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MediaRepositoryImpl$getAltIcon$2(MediaRepositoryImpl mediaRepositoryImpl, String str, int i, Continuation continuation) {
        super(2, continuation);
        this.this$0 = mediaRepositoryImpl;
        this.$packageName = str;
        this.$userId = i;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new MediaRepositoryImpl$getAltIcon$2(this.this$0, this.$packageName, this.$userId, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((MediaRepositoryImpl$getAltIcon$2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.throwOnFailure(obj);
        try {
            return new Icon.Loaded(this.this$0.applicationContext.getPackageManager().getApplicationIcon(this.this$0.applicationContext.getPackageManager().getApplicationInfoAsUser(this.$packageName, 0, this.$userId)), (ContentDescription) null, (Integer) null, 12);
        } catch (PackageManager.NameNotFoundException e) {
            Log.w("MediaRepository", "Cannot find icon for package " + this.$packageName, e);
            return new Icon.Resource(R.drawable.ic_music_note, null);
        }
    }
}
