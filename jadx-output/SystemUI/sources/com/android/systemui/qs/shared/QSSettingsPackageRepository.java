package com.android.systemui.qs.shared;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.os.UserHandle;
import com.android.systemui.user.data.repository.UserRepository;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class QSSettingsPackageRepository {
    public static final Companion Companion = new Companion();
    private static final String DEFAULT_SETTINGS_PACKAGE_NAME = "com.android.settings";
    private final CoroutineScope backgroundScope;
    private final Context context;
    private String settingsPackageName;
    private final UserRepository userRepository;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.qs.shared.QSSettingsPackageRepository$init$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        int label;

        public AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return QSSettingsPackageRepository.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            String str;
            ActivityInfo activityInfo;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            PackageManager packageManager = QSSettingsPackageRepository.this.context.createContextAsUser(UserHandle.of(QSSettingsPackageRepository.this.userRepository.getMainUserId()), 0).getPackageManager();
            QSSettingsPackageRepository qSSettingsPackageRepository = QSSettingsPackageRepository.this;
            ResolveInfo resolveInfo = (ResolveInfo) CollectionsKt___CollectionsKt.firstOrNull((List) packageManager.queryIntentActivities(new Intent("android.settings.SETTINGS"), 1114112));
            if (resolveInfo == null || (activityInfo = resolveInfo.activityInfo) == null || (str = activityInfo.packageName) == null) {
                str = "com.android.settings";
            }
            qSSettingsPackageRepository.settingsPackageName = str;
            return Unit.INSTANCE;
        }
    }

    public QSSettingsPackageRepository(Context context, CoroutineScope coroutineScope, UserRepository userRepository) {
        this.context = context;
        this.backgroundScope = coroutineScope;
        this.userRepository = userRepository;
    }

    public final String getSettingsPackageName() {
        String str = this.settingsPackageName;
        return str == null ? "com.android.settings" : str;
    }

    public final void init() {
        BuildersKt.launch$default(this.backgroundScope, null, null, new AnonymousClass1(null), 3);
    }
}
