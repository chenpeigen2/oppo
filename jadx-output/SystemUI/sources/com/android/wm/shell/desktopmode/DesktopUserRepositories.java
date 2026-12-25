package com.android.wm.shell.desktopmode;

import android.content.Context;
import android.content.pm.UserInfo;
import android.os.UserManager;
import android.support.v4.content.FileProvider$$ExternalSyntheticOutline0;
import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import com.android.internal.protolog.ProtoLog;
import com.android.wm.shell.apptoweb.AppToWebRepositoryImpl$$ExternalSyntheticOutline0;
import com.android.wm.shell.desktopmode.data.DesktopRepository;
import com.android.wm.shell.desktopmode.data.DesktopRepositoryInitializer;
import com.android.wm.shell.desktopmode.data.persistence.DesktopPersistentRepository;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import com.android.wm.shell.shared.annotations.ShellMainThread;
import com.android.wm.shell.shared.desktopmode.DesktopConfig;
import com.android.wm.shell.shared.desktopmode.DesktopState;
import com.android.wm.shell.sysui.ShellController;
import com.android.wm.shell.sysui.ShellInit;
import com.android.wm.shell.sysui.UserChangeListener;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SpreadBuilder;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class DesktopUserRepositories implements UserChangeListener {
    public static final Companion Companion = new Companion(null);
    private static final String TAG = "DesktopUserRepositories";
    private final CoroutineScope bgCoroutineScope;
    private final DesktopUserRepositories$desktopRepoByUserId$1 desktopRepoByUserId;
    private final CoroutineScope mainCoroutineScope;
    private final DesktopPersistentRepository persistentRepository;
    private final DesktopRepositoryInitializer repositoryInitializer;
    private final ShellController shellController;
    private int userId;
    private Map<Integer, List<Integer>> userIdToProfileIdsMap = new LinkedHashMap();
    private final UserManager userManager;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.wm.shell.desktopmode.DesktopUserRepositories$sanitizeUsers$2, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes7.dex */
    final class C18362 extends SuspendLambda implements Function2 {
        final /* synthetic */ List<Integer> $usersToDelete;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C18362(List<Integer> list, Continuation continuation) {
            super(2, continuation);
            this.$usersToDelete = list;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return DesktopUserRepositories.this.new C18362(this.$usersToDelete, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((C18362) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r3v7 */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    DesktopPersistentRepository desktopPersistentRepository = DesktopUserRepositories.this.persistentRepository;
                    List<Integer> list = this.$usersToDelete;
                    this.label = 1;
                    Object objRemoveUsers = desktopPersistentRepository.removeUsers(list, this);
                    this = objRemoveUsers;
                    if (objRemoveUsers == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ResultKt.throwOnFailure(obj);
                    this = this;
                }
            } catch (Exception e) {
                DesktopUserRepositories.this.logE("An exception occurred while updating the persistent repository \n%s", e.getStackTrace());
            }
            return Unit.INSTANCE;
        }
    }

    public DesktopUserRepositories(ShellInit shellInit, ShellController shellController, DesktopPersistentRepository desktopPersistentRepository, DesktopRepositoryInitializer desktopRepositoryInitializer, @ShellMainThread CoroutineScope coroutineScope, @ShellMainThread CoroutineScope coroutineScope2, UserManager userManager, DesktopState desktopState, DesktopConfig desktopConfig) {
        this.shellController = shellController;
        this.persistentRepository = desktopPersistentRepository;
        this.repositoryInitializer = desktopRepositoryInitializer;
        this.mainCoroutineScope = coroutineScope;
        this.bgCoroutineScope = coroutineScope2;
        this.userManager = userManager;
        this.desktopRepoByUserId = new DesktopUserRepositories$desktopRepoByUserId$1(this, desktopConfig);
        int currentUserId = shellController.getCurrentUserId();
        this.userId = currentUserId;
        Map<Integer, List<Integer>> map = this.userIdToProfileIdsMap;
        Integer numValueOf = Integer.valueOf(currentUserId);
        List profiles = userManager.getProfiles(this.userId);
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(profiles, 10));
        Iterator it = profiles.iterator();
        while (it.hasNext()) {
            arrayList.add(Integer.valueOf(((UserInfo) it.next()).id));
        }
        map.put(numValueOf, arrayList);
        if (desktopState.canEnterDesktopMode()) {
            shellInit.addInitCallback(new Runnable() { // from class: com.android.wm.shell.desktopmode.DesktopUserRepositories.2
                @Override // java.lang.Runnable
                public final void run() {
                    DesktopUserRepositories.this.onInit();
                }
            }, this);
        }
    }

    private final void logD(String str, Object... objArr) {
        ShellProtoLogGroup shellProtoLogGroup = ShellProtoLogGroup.WM_SHELL_DESKTOP_MODE;
        String strM = FileProvider$$ExternalSyntheticOutline0.m("%s: ", str);
        SpreadBuilder spreadBuilderM = AppToWebRepositoryImpl$$ExternalSyntheticOutline0.m(2, TAG, objArr);
        ProtoLog.d(shellProtoLogGroup, strM, spreadBuilderM.list.toArray(new Object[spreadBuilderM.list.size()]));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void logE(String str, Object... objArr) {
        ShellProtoLogGroup shellProtoLogGroup = ShellProtoLogGroup.WM_SHELL_DESKTOP_MODE;
        String strM = FileProvider$$ExternalSyntheticOutline0.m("%s: ", str);
        SpreadBuilder spreadBuilderM = AppToWebRepositoryImpl$$ExternalSyntheticOutline0.m(2, TAG, objArr);
        ProtoLog.e(shellProtoLogGroup, strM, spreadBuilderM.list.toArray(new Object[spreadBuilderM.list.size()]));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onInit() {
        this.repositoryInitializer.initialize(this);
        this.shellController.addUserChangeListener(this);
        int currentUserId = this.shellController.getCurrentUserId();
        this.userId = currentUserId;
        Map<Integer, List<Integer>> map = this.userIdToProfileIdsMap;
        Integer numValueOf = Integer.valueOf(currentUserId);
        List<UserInfo> currentUserProfiles = this.shellController.getCurrentUserProfiles();
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(currentUserProfiles, 10));
        Iterator<T> it = currentUserProfiles.iterator();
        while (it.hasNext()) {
            arrayList.add(Integer.valueOf(((UserInfo) it.next()).id));
        }
        map.put(numValueOf, arrayList);
    }

    private final void sanitizeUsers() {
        List aliveUsers = this.userManager.getAliveUsers();
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(aliveUsers, 10));
        Iterator it = aliveUsers.iterator();
        while (it.hasNext()) {
            arrayList.add(Integer.valueOf(((UserInfo) it.next()).id));
        }
        Set<Integer> setKeySet = this.userIdToProfileIdsMap.keySet();
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : setKeySet) {
            if (!arrayList.contains(Integer.valueOf(((Number) obj).intValue()))) {
                arrayList2.add(obj);
            }
        }
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj2 = arrayList2.get(i);
            i++;
            int iIntValue = ((Number) obj2).intValue();
            this.userIdToProfileIdsMap.remove(Integer.valueOf(iIntValue));
            this.desktopRepoByUserId.remove(iIntValue);
        }
        BuildersKt.launch$default(this.mainCoroutineScope, null, null, new C18362(arrayList2, null), 3);
    }

    public final void dump(PrintWriter printWriter, String str) {
        String strM = Bundler$$ExternalSyntheticOutline0.m(str, "    ");
        printWriter.println(str + "DesktopUserRepositories:");
        printWriter.println(strM + "currentUserId=" + this.userId);
        DesktopUserRepositories$desktopRepoByUserId$1 desktopUserRepositories$desktopRepoByUserId$1 = this.desktopRepoByUserId;
        int size = desktopUserRepositories$desktopRepoByUserId$1.size();
        for (int i = 0; i < size; i++) {
            desktopUserRepositories$desktopRepoByUserId$1.keyAt(i);
            desktopUserRepositories$desktopRepoByUserId$1.valueAt(i).dump$frameworks__base__libs__WindowManager__Shell__android_common__WindowManager_Shell(printWriter, strM);
        }
    }

    public final void forAllRepositories(Function1 function1) {
        DesktopUserRepositories$desktopRepoByUserId$1 desktopUserRepositories$desktopRepoByUserId$1 = this.desktopRepoByUserId;
        int size = desktopUserRepositories$desktopRepoByUserId$1.size();
        for (int i = 0; i < size; i++) {
            desktopUserRepositories$desktopRepoByUserId$1.keyAt(i);
            function1.invoke(desktopUserRepositories$desktopRepoByUserId$1.valueAt(i));
        }
    }

    public final DesktopRepository getCurrent() {
        return this.desktopRepoByUserId.getOrCreate(this.userId);
    }

    public final DesktopRepository getProfile(int i) {
        for (Map.Entry<Integer, List<Integer>> entry : this.userIdToProfileIdsMap.entrySet()) {
            int iIntValue = entry.getKey().intValue();
            if (entry.getValue().contains(Integer.valueOf(i))) {
                return this.desktopRepoByUserId.getOrCreate(iIntValue);
            }
        }
        return this.desktopRepoByUserId.getOrCreate(i);
    }

    public final Set<DesktopRepository> getRepositoriesWithDeskId(int i) {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        DesktopUserRepositories$desktopRepoByUserId$1 desktopUserRepositories$desktopRepoByUserId$1 = this.desktopRepoByUserId;
        int size = desktopUserRepositories$desktopRepoByUserId$1.size();
        for (int i2 = 0; i2 < size; i2++) {
            desktopUserRepositories$desktopRepoByUserId$1.keyAt(i2);
            DesktopRepository desktopRepositoryValueAt = desktopUserRepositories$desktopRepoByUserId$1.valueAt(i2);
            if (desktopRepositoryValueAt.getAllDeskIds().contains(Integer.valueOf(i))) {
                linkedHashSet.add(desktopRepositoryValueAt);
            }
        }
        return linkedHashSet;
    }

    public final int getUserIdForProfile(int i) {
        List<Integer> list = this.userIdToProfileIdsMap.get(Integer.valueOf(this.userId));
        return (list == null || !list.contains(Integer.valueOf(i))) ? i : this.userId;
    }

    @Override // com.android.wm.shell.sysui.UserChangeListener
    public void onUserChanged(int i, Context context) {
        logD("onUserChanged previousUserId=%d, newUserId=%d", Integer.valueOf(this.userId), Integer.valueOf(i));
        this.userId = i;
        sanitizeUsers();
    }

    @Override // com.android.wm.shell.sysui.UserChangeListener
    public void onUserProfilesChanged(List<UserInfo> list) {
        logD("onUserProfilesChanged profiles=%s", list.toString());
        Map<Integer, List<Integer>> map = this.userIdToProfileIdsMap;
        Integer numValueOf = Integer.valueOf(this.userId);
        List<UserInfo> list2 = list;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
        Iterator<T> it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(Integer.valueOf(((UserInfo) it.next()).id));
        }
        map.put(numValueOf, arrayList);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}
