package com.android.systemui.notifications.intelligence.rules.data.repository;

import android.R;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.pm.UserInfo;
import android.graphics.drawable.Drawable;
import android.os.UserHandle;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.log.core.Logger;
import com.android.systemui.notifications.content.icon.AppIconProvider;
import com.android.systemui.notifications.intelligence.rules.shared.model.AppModel;
import com.android.systemui.user.data.model.SelectedUserModel;
import com.android.systemui.user.data.repository.UserRepository;
import java.util.ArrayList;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class InstalledAppsRepositoryImpl implements InstalledAppsRepository {
    private final AppIconProvider appIconProvider;
    private final CoroutineDispatcher backgroundDispatcher;
    private final Logger logger;
    private final PackageManager packageManager;
    private final UserRepository userRepository;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.notifications.intelligence.rules.data.repository.InstalledAppsRepositoryImpl$fetchInstalledApps$2, reason: invalid class name */
    /* loaded from: classes6.dex */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        final /* synthetic */ Context $context;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(Context context, Continuation continuation) {
            super(2, continuation);
            this.$context = context;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return InstalledAppsRepositoryImpl.this.new AnonymousClass2(this.$context, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            UserInfo userInfo = ((SelectedUserModel) InstalledAppsRepositoryImpl.this.userRepository.getSelectedUser().getValue()).getUserInfo();
            List<ApplicationInfo> installedApplicationsAsUser = InstalledAppsRepositoryImpl.this.packageManager.getInstalledApplicationsAsUser(0, userInfo.id);
            InstalledAppsRepositoryImpl installedAppsRepositoryImpl = InstalledAppsRepositoryImpl.this;
            Context context = this.$context;
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(installedApplicationsAsUser, 10));
            for (ApplicationInfo applicationInfo : installedApplicationsAsUser) {
                applicationInfo.getClass();
                arrayList.add(installedAppsRepositoryImpl.toAppModel(applicationInfo, userInfo.getUserHandle(), context));
            }
            return arrayList;
        }
    }

    public InstalledAppsRepositoryImpl(CoroutineDispatcher coroutineDispatcher, PackageManager packageManager, AppIconProvider appIconProvider, UserRepository userRepository, LogBuffer logBuffer) {
        this.backgroundDispatcher = coroutineDispatcher;
        this.packageManager = packageManager;
        this.appIconProvider = appIconProvider;
        this.userRepository = userRepository;
        this.logger = new Logger(logBuffer, "InstalledAppsRepository");
    }

    private static /* synthetic */ void getBackgroundDispatcher$annotations() {
    }

    @Override // com.android.systemui.notifications.intelligence.rules.data.repository.InstalledAppsRepository
    @SuppressLint({"QueryPermissionsNeeded"})
    public Object fetchInstalledApps(Context context, Continuation continuation) {
        return BuildersKt.withContext(this.backgroundDispatcher, new AnonymousClass2(context, null), continuation);
    }

    @Override // com.android.systemui.notifications.intelligence.rules.data.repository.InstalledAppsRepository
    public Object lookupApp(int i, Context context, Continuation continuation) {
        String nameForUid = this.packageManager.getNameForUid(i);
        if (nameForUid != null) {
            int userId = UserHandle.getUserId(i);
            UserHandle userHandleForUid = UserHandle.getUserHandleForUid(i);
            ApplicationInfo applicationInfoAsUser = this.packageManager.getApplicationInfoAsUser(nameForUid, 0, userId);
            userHandleForUid.getClass();
            return toAppModel(applicationInfoAsUser, userHandleForUid, context);
        }
        Logger logger = this.logger;
        InstalledAppsRepositoryImpl$$ExternalSyntheticLambda0 installedAppsRepositoryImpl$$ExternalSyntheticLambda0 = new InstalledAppsRepositoryImpl$$ExternalSyntheticLambda0(1);
        LogMessage logMessageObtain = logger.getBuffer().obtain(logger.getTag(), LogLevel.ERROR, installedAppsRepositoryImpl$$ExternalSyntheticLambda0, null);
        logMessageObtain.setInt1(i);
        logger.getBuffer().commit(logMessageObtain);
        return null;
    }

    public final AppModel toAppModel(ApplicationInfo applicationInfo, UserHandle userHandle, Context context) {
        Drawable drawable;
        int i = applicationInfo.uid;
        String string = applicationInfo.loadLabel(this.packageManager).toString();
        String str = applicationInfo.packageName;
        try {
            drawable = this.appIconProvider.getOrFetchAppIcon(str, userHandle, "notificationRule");
        } catch (PackageManager.NameNotFoundException unused) {
            Logger logger = this.logger;
            InstalledAppsRepositoryImpl$$ExternalSyntheticLambda0 installedAppsRepositoryImpl$$ExternalSyntheticLambda0 = new InstalledAppsRepositoryImpl$$ExternalSyntheticLambda0(0);
            LogMessage logMessageObtain = logger.getBuffer().obtain(logger.getTag(), LogLevel.WARNING, installedAppsRepositoryImpl$$ExternalSyntheticLambda0, null);
            logMessageObtain.setStr1(str);
            logger.getBuffer().commit(logMessageObtain);
            drawable = context.getDrawable(R.drawable.sym_def_app_icon);
            drawable.getClass();
        }
        return new AppModel(i, string, drawable, applicationInfo.packageName);
    }
}
