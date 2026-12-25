package com.android.systemui.wallpapers.data.repository;

import com.android.systemui.user.data.model.SelectedUserModel;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
final class WallpaperRepositoryImpl$getWallpaper$2 extends SuspendLambda implements Function2 {
    final /* synthetic */ SelectedUserModel $selectedUser;
    final /* synthetic */ int $which;
    int label;
    final /* synthetic */ WallpaperRepositoryImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WallpaperRepositoryImpl$getWallpaper$2(int i, SelectedUserModel selectedUserModel, WallpaperRepositoryImpl wallpaperRepositoryImpl, Continuation continuation) {
        super(2, continuation);
        this.$which = i;
        this.this$0 = wallpaperRepositoryImpl;
        this.$selectedUser = selectedUserModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new WallpaperRepositoryImpl$getWallpaper$2(this.$which, this.$selectedUser, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((WallpaperRepositoryImpl$getWallpaper$2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            return (this.$which == 2 && this.this$0.wallpaperManager.lockScreenWallpaperExists()) ? this.this$0.wallpaperManager.getWallpaperInfo(2, this.$selectedUser.getUserInfo().id) : this.this$0.wallpaperManager.getWallpaperInfoForUser(this.$selectedUser.getUserInfo().id);
        }
        Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
        return null;
    }
}
