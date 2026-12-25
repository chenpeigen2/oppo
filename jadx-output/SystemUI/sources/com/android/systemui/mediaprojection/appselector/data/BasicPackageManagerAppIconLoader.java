package com.android.systemui.mediaprojection.appselector.data;

import android.content.ComponentName;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.os.RemoteException;
import com.android.systemui.shared.system.PackageManagerWrapper;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class BasicPackageManagerAppIconLoader implements BasicAppIconLoader {
    private final CoroutineDispatcher backgroundDispatcher;
    private final PackageManager packageManager;
    private final PackageManagerWrapper packageManagerWrapper;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.mediaprojection.appselector.data.BasicPackageManagerAppIconLoader$loadIcon$2, reason: invalid class name */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        final /* synthetic */ ComponentName $component;
        final /* synthetic */ int $userId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(ComponentName componentName, int i, Continuation continuation) {
            super(2, continuation);
            this.$component = componentName;
            this.$userId = i;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return BasicPackageManagerAppIconLoader.this.new AnonymousClass2(this.$component, this.$userId, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            ActivityInfo activityInfo;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            PackageManagerWrapper packageManagerWrapper = BasicPackageManagerAppIconLoader.this.packageManagerWrapper;
            ComponentName componentName = this.$component;
            int i = this.$userId;
            packageManagerWrapper.getClass();
            try {
                activityInfo = PackageManagerWrapper.mIPackageManager.getActivityInfo(componentName, 128L, i);
            } catch (RemoteException e) {
                e.printStackTrace();
                activityInfo = null;
            }
            if (activityInfo != null) {
                return activityInfo.loadIcon(BasicPackageManagerAppIconLoader.this.packageManager);
            }
            return null;
        }
    }

    public BasicPackageManagerAppIconLoader(CoroutineDispatcher coroutineDispatcher, PackageManagerWrapper packageManagerWrapper, PackageManager packageManager) {
        this.backgroundDispatcher = coroutineDispatcher;
        this.packageManagerWrapper = packageManagerWrapper;
        this.packageManager = packageManager;
    }

    @Override // com.android.systemui.mediaprojection.appselector.data.BasicAppIconLoader
    public Object loadIcon(int i, ComponentName componentName, Continuation continuation) {
        return BuildersKt.withContext(this.backgroundDispatcher, new AnonymousClass2(componentName, i, null), continuation);
    }
}
