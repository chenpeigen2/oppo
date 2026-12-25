package com.android.wm.shell.desktopmode.data.persistence;

import android.content.Context;
import android.util.ArrayMap;
import android.util.ArraySet;
import androidx.datastore.DataStoreFile;
import androidx.datastore.core.CorruptionException;
import androidx.datastore.core.DataStore;
import androidx.datastore.core.DataStoreFactory;
import androidx.datastore.core.Serializer;
import androidx.datastore.core.handlers.ReplaceFileCorruptionHandler;
import com.android.framework.protobuf.InvalidProtocolBufferException;
import com.android.wm.shell.desktopmode.data.Desk;
import com.android.wm.shell.desktopmode.data.DesktopDisplay;
import com.android.wm.shell.desktopmode.data.persistence.Desktop;
import com.android.wm.shell.desktopmode.data.persistence.DesktopPersistentRepositories;
import com.android.wm.shell.desktopmode.data.persistence.DesktopRepositoryState;
import com.android.wm.shell.desktopmode.data.persistence.DesktopTask;
import com.android.wm.shell.desktopmode.data.persistence.PackageState;
import com.android.wm.shell.desktopmode.data.persistence.PreservedDisplay;
import com.android.wm.shell.desktopmode.data.persistence.Rect;
import com.android.wm.shell.desktopmode.data.persistence.RectF;
import com.android.wm.shell.shared.annotations.ShellBackgroundThread;
import java.io.File;
import java.io.InputStream;
import java.io.OutputStream;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class DesktopPersistentRepository {
    public static final Companion Companion = new Companion(null);
    private static final int DEFAULT_DESKTOP_ID = 0;
    private static final String DESKTOP_REPOSITORIES_DATASTORE_FILE = "desktop_persistent_repositories.pb";
    private static final String TAG = "DesktopPersistenceRepo";
    private final DataStore dataStore;
    private final Flow dataStoreFlow;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.wm.shell.desktopmode.data.persistence.DesktopPersistentRepository$addOrUpdateDesktop$1, reason: invalid class name */
    /* loaded from: classes7.dex */
    final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        int I$1;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return DesktopPersistentRepository.this.addOrUpdateDesktop(0, 0, null, null, null, null, null, null, this);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.wm.shell.desktopmode.data.persistence.DesktopPersistentRepository$addOrUpdateDesktop$2, reason: invalid class name */
    /* loaded from: classes7.dex */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        final /* synthetic */ int $desktopId;
        final /* synthetic */ ArrayList<Integer> $freeformTasksInZOrder;
        final /* synthetic */ Integer $leftTiledTask;
        final /* synthetic */ ArraySet<Integer> $minimizedTasks;
        final /* synthetic */ Integer $rightTiledTask;
        final /* synthetic */ String $uniqueDisplayId;
        final /* synthetic */ int $userId;
        final /* synthetic */ ArraySet<Integer> $visibleTasks;
        /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ DesktopPersistentRepository this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(int i, DesktopPersistentRepository desktopPersistentRepository, ArrayList<Integer> arrayList, int i2, ArraySet<Integer> arraySet, ArraySet<Integer> arraySet2, Integer num, Integer num2, String str, Continuation continuation) {
            super(2, continuation);
            this.$userId = i;
            this.this$0 = desktopPersistentRepository;
            this.$freeformTasksInZOrder = arrayList;
            this.$desktopId = i2;
            this.$visibleTasks = arraySet;
            this.$minimizedTasks = arraySet2;
            this.$leftTiledTask = num;
            this.$rightTiledTask = num2;
            this.$uniqueDisplayId = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$userId, this.this$0, this.$freeformTasksInZOrder, this.$desktopId, this.$visibleTasks, this.$minimizedTasks, this.$leftTiledTask, this.$rightTiledTask, this.$uniqueDisplayId, continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(DesktopPersistentRepositories desktopPersistentRepositories, Continuation continuation) {
            return ((AnonymousClass2) create(desktopPersistentRepositories, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            DesktopPersistentRepositories desktopPersistentRepositories = (DesktopPersistentRepositories) this.L$0;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            DesktopRepositoryState desktopRepoByUserOrDefault = desktopPersistentRepositories.getDesktopRepoByUserOrDefault(this.$userId, DesktopRepositoryState.getDefaultInstance());
            if (this.this$0.isEmptyDesk(this.$freeformTasksInZOrder)) {
                DesktopPersistentRepositories desktopPersistentRepositoriesBuild = desktopPersistentRepositories.toBuilder().putDesktopRepoByUser(this.$userId, desktopRepoByUserOrDefault.toBuilder().removeDesktop(this.$desktopId).build()).build();
                desktopPersistentRepositoriesBuild.getClass();
                return desktopPersistentRepositoriesBuild;
            }
            Companion companion = DesktopPersistentRepository.Companion;
            DesktopPersistentRepository desktopPersistentRepository = this.this$0;
            desktopRepoByUserOrDefault.getClass();
            DesktopPersistentRepositories desktopPersistentRepositoriesBuild2 = desktopPersistentRepositories.toBuilder().putDesktopRepoByUser(this.$userId, desktopRepoByUserOrDefault.toBuilder().putDesktop(this.$desktopId, companion.updateUniqueDisplayId(companion.updateZOrder(Companion.updateTaskStates$default(companion, DesktopPersistentRepository.getDesktop$default(desktopPersistentRepository, desktopRepoByUserOrDefault, this.$desktopId, 0, 4, null).toBuilder(), this.$visibleTasks, this.$minimizedTasks, this.$freeformTasksInZOrder, this.$leftTiledTask, this.$rightTiledTask, null, null, 96, null), this.$freeformTasksInZOrder), this.$uniqueDisplayId).build()).build()).build();
            desktopPersistentRepositoriesBuild2.getClass();
            return desktopPersistentRepositoriesBuild2;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.wm.shell.desktopmode.data.persistence.DesktopPersistentRepository$addOrUpdateRepository$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes7.dex */
    final class C18641 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        public C18641(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return DesktopPersistentRepository.this.addOrUpdateRepository(0, null, null, null, null, this);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.wm.shell.desktopmode.data.persistence.DesktopPersistentRepository$addOrUpdateRepository$2, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes7.dex */
    final class C18652 extends SuspendLambda implements Function2 {
        final /* synthetic */ Map<String, Integer> $activeDeskIdToUniqueDisplayId;
        final /* synthetic */ List<Desk> $desks;
        final /* synthetic */ ArrayMap<String, DesktopDisplay> $preservedDisplays;
        final /* synthetic */ ArrayMap<String, android.graphics.RectF> $rememberedBoundsRatioByPackageName;
        final /* synthetic */ int $userId;
        /* synthetic */ Object L$0;
        Object L$1;
        int label;
        final /* synthetic */ DesktopPersistentRepository this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C18652(List<Desk> list, DesktopPersistentRepository desktopPersistentRepository, ArrayMap<String, DesktopDisplay> arrayMap, ArrayMap<String, android.graphics.RectF> arrayMap2, int i, Map<String, Integer> map, Continuation continuation) {
            super(2, continuation);
            this.$desks = list;
            this.this$0 = desktopPersistentRepository;
            this.$preservedDisplays = arrayMap;
            this.$rememberedBoundsRatioByPackageName = arrayMap2;
            this.$userId = i;
            this.$activeDeskIdToUniqueDisplayId = map;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            C18652 c18652 = new C18652(this.$desks, this.this$0, this.$preservedDisplays, this.$rememberedBoundsRatioByPackageName, this.$userId, this.$activeDeskIdToUniqueDisplayId, continuation);
            c18652.L$0 = obj;
            return c18652;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(DesktopPersistentRepositories desktopPersistentRepositories, Continuation continuation) {
            return ((C18652) create(desktopPersistentRepositories, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            DesktopRepositoryState.Builder builder;
            DesktopPersistentRepositories desktopPersistentRepositories = (DesktopPersistentRepositories) this.L$0;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                DesktopRepositoryState.Builder builder2 = DesktopRepositoryState.getDefaultInstance().toBuilder();
                List<Desk> list = this.$desks;
                DesktopPersistentRepository desktopPersistentRepository = this.this$0;
                Map<String, Integer> map = this.$activeDeskIdToUniqueDisplayId;
                for (Desk desk : list) {
                    if (!desktopPersistentRepository.isEmptyDesk(desk.getFreeformTasksInZOrder())) {
                        Companion companion = DesktopPersistentRepository.Companion;
                        builder2.putDesktop(desk.getDeskId(), companion.updateUniqueDisplayId(companion.updateZOrder(companion.updateTaskStates(Desktop.getDefaultInstance().toBuilder().setDesktopId(desk.getDeskId()), desk.getVisibleTasks(), desk.getMinimizedTasks(), desk.getFreeformTasksInZOrder(), desk.getLeftTiledTaskId(), desk.getRightTiledTaskId(), desk.getBoundsByTaskId(), desk.getBoundsBeforeSnapOrMaximizeByTaskId()), desk.getFreeformTasksInZOrder()), desk.getUniqueDisplayId()).build());
                        String uniqueDisplayId = desk.getUniqueDisplayId();
                        if (uniqueDisplayId != null) {
                            Integer num = map.get(uniqueDisplayId);
                            int deskId = desk.getDeskId();
                            if (num != null && num.intValue() == deskId) {
                                builder2.putActiveDeskByUniqueDisplayId(uniqueDisplayId, desk.getDeskId());
                            }
                        }
                    }
                }
                DesktopPersistentRepository desktopPersistentRepository2 = this.this$0;
                builder2.getClass();
                desktopPersistentRepository2.addOrUpdatePreservedDisplays(builder2, this.$preservedDisplays);
                DesktopPersistentRepository desktopPersistentRepository3 = this.this$0;
                ArrayMap<String, android.graphics.RectF> arrayMap = this.$rememberedBoundsRatioByPackageName;
                this.L$0 = desktopPersistentRepositories;
                this.L$1 = builder2;
                this.label = 1;
                if (desktopPersistentRepository3.addOrUpdatePackageState(builder2, arrayMap, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                builder = builder2;
            } else {
                if (i != 1) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                builder = (DesktopRepositoryState.Builder) this.L$1;
                ResultKt.throwOnFailure(obj);
            }
            return desktopPersistentRepositories.toBuilder().putDesktopRepoByUser(this.$userId, builder.build()).build();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.wm.shell.desktopmode.data.persistence.DesktopPersistentRepository$getDesktopRepositoryState$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes7.dex */
    final class C18661 extends ContinuationImpl {
        int I$0;
        int label;
        /* synthetic */ Object result;

        public C18661(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return DesktopPersistentRepository.this.getDesktopRepositoryState(0, this);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.wm.shell.desktopmode.data.persistence.DesktopPersistentRepository$getUserDesktopRepositoryMap$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes7.dex */
    final class C18671 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public C18671(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return DesktopPersistentRepository.this.getUserDesktopRepositoryMap(this);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.wm.shell.desktopmode.data.persistence.DesktopPersistentRepository$readDesktop$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes7.dex */
    final class C18681 extends ContinuationImpl {
        int I$0;
        int I$1;
        int label;
        /* synthetic */ Object result;

        public C18681(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return DesktopPersistentRepository.this.readDesktop(0, 0, this);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.wm.shell.desktopmode.data.persistence.DesktopPersistentRepository$removeDesktop$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes7.dex */
    final class C18691 extends ContinuationImpl {
        int I$0;
        int I$1;
        int label;
        /* synthetic */ Object result;

        public C18691(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return DesktopPersistentRepository.this.removeDesktop(0, 0, this);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.wm.shell.desktopmode.data.persistence.DesktopPersistentRepository$removeDesktop$2, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes7.dex */
    final class C18702 extends SuspendLambda implements Function2 {
        final /* synthetic */ int $desktopId;
        final /* synthetic */ int $userId;
        /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C18702(int i, int i2, Continuation continuation) {
            super(2, continuation);
            this.$userId = i;
            this.$desktopId = i2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            C18702 c18702 = new C18702(this.$userId, this.$desktopId, continuation);
            c18702.L$0 = obj;
            return c18702;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(DesktopPersistentRepositories desktopPersistentRepositories, Continuation continuation) {
            return ((C18702) create(desktopPersistentRepositories, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            DesktopPersistentRepositories desktopPersistentRepositories = (DesktopPersistentRepositories) this.L$0;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            return desktopPersistentRepositories.toBuilder().putDesktopRepoByUser(this.$userId, desktopPersistentRepositories.getDesktopRepoByUserOrDefault(this.$userId, DesktopRepositoryState.getDefaultInstance()).toBuilder().removeDesktop(this.$desktopId).build()).build();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.wm.shell.desktopmode.data.persistence.DesktopPersistentRepository$removeUsers$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes7.dex */
    final class C18711 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C18711(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return DesktopPersistentRepository.this.removeUsers(null, this);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.wm.shell.desktopmode.data.persistence.DesktopPersistentRepository$removeUsers$2, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes7.dex */
    final class C18722 extends SuspendLambda implements Function2 {
        final /* synthetic */ List<Integer> $uids;
        /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C18722(List<Integer> list, Continuation continuation) {
            super(2, continuation);
            this.$uids = list;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            C18722 c18722 = new C18722(this.$uids, continuation);
            c18722.L$0 = obj;
            return c18722;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(DesktopPersistentRepositories desktopPersistentRepositories, Continuation continuation) {
            return ((C18722) create(desktopPersistentRepositories, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            DesktopPersistentRepositories desktopPersistentRepositories = (DesktopPersistentRepositories) this.L$0;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            DesktopPersistentRepositories.Builder builder = desktopPersistentRepositories.toBuilder();
            Iterator<T> it = this.$uids.iterator();
            while (it.hasNext()) {
                builder.removeDesktopRepoByUser(((Number) it.next()).intValue());
            }
            return builder.build();
        }
    }

    public DesktopPersistentRepository(Context context, @ShellBackgroundThread CoroutineScope coroutineScope) {
        DataStoreFactory dataStoreFactory = DataStoreFactory.INSTANCE;
        Companion.DesktopPersistentRepositoriesSerializer desktopPersistentRepositoriesSerializer = Companion.DesktopPersistentRepositoriesSerializer.INSTANCE;
        ReplaceFileCorruptionHandler replaceFileCorruptionHandler = new ReplaceFileCorruptionHandler(new DesktopPersistentRepository$$ExternalSyntheticLambda0());
        DesktopPersistentRepository$$ExternalSyntheticLambda1 desktopPersistentRepository$$ExternalSyntheticLambda1 = new DesktopPersistentRepository$$ExternalSyntheticLambda1();
        desktopPersistentRepository$$ExternalSyntheticLambda1.f$0 = context;
        VarHandle.storeStoreFence();
        this(DataStoreFactory.create$default(dataStoreFactory, desktopPersistentRepositoriesSerializer, replaceFileCorruptionHandler, null, coroutineScope, desktopPersistentRepository$$ExternalSyntheticLambda1, 4));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DesktopPersistentRepositories _init_$lambda$0(CorruptionException corruptionException) {
        return DesktopPersistentRepositories.getDefaultInstance();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final File _init_$lambda$1(Context context) {
        return DataStoreFile.dataStoreFile(context, DESKTOP_REPOSITORIES_DATASTORE_FILE);
    }

    public static /* synthetic */ Object addOrUpdateDesktop$default(DesktopPersistentRepository desktopPersistentRepository, int i, int i2, String str, ArraySet arraySet, ArraySet arraySet2, ArrayList arrayList, Integer num, Integer num2, Continuation continuation, int i3, Object obj) {
        Integer num3;
        DesktopPersistentRepository desktopPersistentRepository2;
        int i4;
        Continuation continuation2;
        if ((i3 & 2) != 0) {
            i2 = 0;
        }
        int i5 = i2;
        String str2 = (i3 & 4) != 0 ? null : str;
        ArraySet arraySet3 = (i3 & 8) != 0 ? new ArraySet() : arraySet;
        ArraySet arraySet4 = (i3 & 16) != 0 ? new ArraySet() : arraySet2;
        ArrayList arrayList2 = (i3 & 32) != 0 ? new ArrayList() : arrayList;
        Integer num4 = (i3 & 64) != 0 ? null : num;
        if ((i3 & 128) != 0) {
            num3 = null;
            desktopPersistentRepository2 = desktopPersistentRepository;
            continuation2 = continuation;
            i4 = i;
        } else {
            num3 = num2;
            desktopPersistentRepository2 = desktopPersistentRepository;
            i4 = i;
            continuation2 = continuation;
        }
        return desktopPersistentRepository2.addOrUpdateDesktop(i4, i5, str2, arraySet3, arraySet4, arrayList2, num4, num3, continuation2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object addOrUpdatePackageState(DesktopRepositoryState.Builder builder, ArrayMap<String, android.graphics.RectF> arrayMap, Continuation continuation) {
        builder.clearPackageStateByPackageName();
        for (Map.Entry<String, android.graphics.RectF> entry : arrayMap.entrySet()) {
            String key = entry.getKey();
            android.graphics.RectF value = entry.getValue();
            PackageState.Builder builderNewBuilder = PackageState.newBuilder();
            Companion companion = Companion;
            value.getClass();
            builder.putPackageStateByPackageName(key, builderNewBuilder.setRememberedBoundsRatio(companion.toRectFProto(value)).build());
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void addOrUpdatePreservedDisplays(DesktopRepositoryState.Builder builder, ArrayMap<String, DesktopDisplay> arrayMap) {
        builder.clearPreservedDisplayByUniqueId();
        for (Map.Entry<String, DesktopDisplay> entry : arrayMap.entrySet()) {
            PreservedDisplay.Builder builderNewBuilder = PreservedDisplay.newBuilder();
            Integer activeDeskId = entry.getValue().getActiveDeskId();
            if (activeDeskId != null) {
                builderNewBuilder.setActiveDeskId(activeDeskId.intValue());
            }
            for (Desk desk : entry.getValue().getOrderedDesks()) {
                Companion companion = Companion;
                builderNewBuilder.putPreservedDesktop(desk.getDeskId(), companion.updateUniqueDisplayId(companion.updateZOrder(companion.updateTaskStates(Desktop.newBuilder().setDesktopId(desk.getDeskId()).setDisplayId(desk.getDisplayId()), desk.getVisibleTasks(), desk.getMinimizedTasks(), desk.getFreeformTasksInZOrder(), desk.getLeftTiledTaskId(), desk.getRightTiledTaskId(), desk.getBoundsByTaskId(), desk.getBoundsBeforeSnapOrMaximizeByTaskId()), desk.getFreeformTasksInZOrder()), desk.getUniqueDisplayId()).build());
            }
            builder.putPreservedDisplayByUniqueId(entry.getKey(), builderNewBuilder.build());
        }
    }

    private final Desktop getDesktop(DesktopRepositoryState desktopRepositoryState, int i, int i2) {
        return desktopRepositoryState.getDesktopOrDefault(i, Desktop.newBuilder().setDesktopId(i).setDisplayId(i2).build());
    }

    public static /* synthetic */ Desktop getDesktop$default(DesktopPersistentRepository desktopPersistentRepository, DesktopRepositoryState desktopRepositoryState, int i, int i2, int i3, Object obj) {
        if ((i3 & 4) != 0) {
            i2 = 0;
        }
        return desktopPersistentRepository.getDesktop(desktopRepositoryState, i, i2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean isEmptyDesk(ArrayList<Integer> arrayList) {
        return arrayList.isEmpty();
    }

    public static /* synthetic */ Object readDesktop$default(DesktopPersistentRepository desktopPersistentRepository, int i, int i2, Continuation continuation, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i2 = 0;
        }
        return desktopPersistentRepository.readDesktop(i, i2, continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0016  */
    @kotlin.Deprecated
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object addOrUpdateDesktop(int r16, int r17, java.lang.String r18, android.util.ArraySet<java.lang.Integer> r19, android.util.ArraySet<java.lang.Integer> r20, java.util.ArrayList<java.lang.Integer> r21, java.lang.Integer r22, java.lang.Integer r23, kotlin.coroutines.Continuation r24) {
        /*
            r15 = this;
            r0 = r24
            boolean r1 = r0 instanceof com.android.wm.shell.desktopmode.data.persistence.DesktopPersistentRepository.AnonymousClass1
            if (r1 == 0) goto L16
            r1 = r0
            com.android.wm.shell.desktopmode.data.persistence.DesktopPersistentRepository$addOrUpdateDesktop$1 r1 = (com.android.wm.shell.desktopmode.data.persistence.DesktopPersistentRepository.AnonymousClass1) r1
            int r3 = r1.label
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = r3 & r4
            if (r5 == 0) goto L16
            int r3 = r3 - r4
            r1.label = r3
        L14:
            r11 = r1
            goto L1c
        L16:
            com.android.wm.shell.desktopmode.data.persistence.DesktopPersistentRepository$addOrUpdateDesktop$1 r1 = new com.android.wm.shell.desktopmode.data.persistence.DesktopPersistentRepository$addOrUpdateDesktop$1
            r1.<init>(r0)
            goto L14
        L1c:
            java.lang.Object r0 = r11.result
            java.lang.Object r12 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r11.label
            r13 = 1
            if (r1 == 0) goto L4c
            if (r1 != r13) goto L45
            java.lang.Object r1 = r11.L$5
            java.lang.Integer r1 = (java.lang.Integer) r1
            java.lang.Object r1 = r11.L$4
            java.lang.Integer r1 = (java.lang.Integer) r1
            java.lang.Object r1 = r11.L$3
            java.util.ArrayList r1 = (java.util.ArrayList) r1
            java.lang.Object r1 = r11.L$2
            android.util.ArraySet r1 = (android.util.ArraySet) r1
            java.lang.Object r1 = r11.L$1
            android.util.ArraySet r1 = (android.util.ArraySet) r1
            java.lang.Object r1 = r11.L$0
            java.lang.String r1 = (java.lang.String) r1
            kotlin.ResultKt.throwOnFailure(r0)     // Catch: java.lang.Exception -> L9d
            goto La5
        L45:
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r0)
            r0 = 0
            return r0
        L4c:
            kotlin.ResultKt.throwOnFailure(r0)
            androidx.datastore.core.DataStore r14 = r15.dataStore     // Catch: java.lang.Exception -> L9d
            com.android.wm.shell.desktopmode.data.persistence.DesktopPersistentRepository$addOrUpdateDesktop$2 r0 = new com.android.wm.shell.desktopmode.data.persistence.DesktopPersistentRepository$addOrUpdateDesktop$2     // Catch: java.lang.Exception -> L9d
            r10 = 0
            r2 = r15
            r1 = r16
            r4 = r17
            r9 = r18
            r5 = r19
            r6 = r20
            r3 = r21
            r7 = r22
            r8 = r23
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10)     // Catch: java.lang.Exception -> L9d
            java.lang.Object r1 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r18)     // Catch: java.lang.Exception -> L9d
            r11.L$0 = r1     // Catch: java.lang.Exception -> L9d
            java.lang.Object r1 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r19)     // Catch: java.lang.Exception -> L9d
            r11.L$1 = r1     // Catch: java.lang.Exception -> L9d
            java.lang.Object r1 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r20)     // Catch: java.lang.Exception -> L9d
            r11.L$2 = r1     // Catch: java.lang.Exception -> L9d
            java.lang.Object r1 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r21)     // Catch: java.lang.Exception -> L9d
            r11.L$3 = r1     // Catch: java.lang.Exception -> L9d
            java.lang.Object r1 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r22)     // Catch: java.lang.Exception -> L9d
            r11.L$4 = r1     // Catch: java.lang.Exception -> L9d
            java.lang.Object r1 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r23)     // Catch: java.lang.Exception -> L9d
            r11.L$5 = r1     // Catch: java.lang.Exception -> L9d
            r1 = r16
            r11.I$0 = r1     // Catch: java.lang.Exception -> L9d
            r4 = r17
            r11.I$1 = r4     // Catch: java.lang.Exception -> L9d
            r11.label = r13     // Catch: java.lang.Exception -> L9d
            java.lang.Object r0 = r14.updateData(r0, r11)     // Catch: java.lang.Exception -> L9d
            if (r0 != r12) goto La5
            return r12
        L9d:
            r0 = move-exception
            java.lang.String r1 = "DesktopPersistenceRepo"
            java.lang.String r2 = "Error in updating desktop mode related data, data is stored in a file named desktop_persistent_repositories.pb"
            android.util.Log.e(r1, r2, r0)
        La5:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.wm.shell.desktopmode.data.persistence.DesktopPersistentRepository.addOrUpdateDesktop(int, int, java.lang.String, android.util.ArraySet, android.util.ArraySet, java.util.ArrayList, java.lang.Integer, java.lang.Integer, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object addOrUpdateRepository(int r13, java.util.List<com.android.wm.shell.desktopmode.data.Desk> r14, java.util.Map<java.lang.String, java.lang.Integer> r15, android.util.ArrayMap<java.lang.String, com.android.wm.shell.desktopmode.data.DesktopDisplay> r16, android.util.ArrayMap<java.lang.String, android.graphics.RectF> r17, kotlin.coroutines.Continuation r18) {
        /*
            r12 = this;
            r0 = r18
            boolean r1 = r0 instanceof com.android.wm.shell.desktopmode.data.persistence.DesktopPersistentRepository.C18641
            if (r1 == 0) goto L16
            r1 = r0
            com.android.wm.shell.desktopmode.data.persistence.DesktopPersistentRepository$addOrUpdateRepository$1 r1 = (com.android.wm.shell.desktopmode.data.persistence.DesktopPersistentRepository.C18641) r1
            int r3 = r1.label
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = r3 & r4
            if (r5 == 0) goto L16
            int r3 = r3 - r4
            r1.label = r3
        L14:
            r8 = r1
            goto L1c
        L16:
            com.android.wm.shell.desktopmode.data.persistence.DesktopPersistentRepository$addOrUpdateRepository$1 r1 = new com.android.wm.shell.desktopmode.data.persistence.DesktopPersistentRepository$addOrUpdateRepository$1
            r1.<init>(r0)
            goto L14
        L1c:
            java.lang.Object r0 = r8.result
            java.lang.Object r9 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r8.label
            r10 = 1
            if (r1 == 0) goto L44
            if (r1 != r10) goto L3d
            java.lang.Object r1 = r8.L$3
            android.util.ArrayMap r1 = (android.util.ArrayMap) r1
            java.lang.Object r1 = r8.L$2
            android.util.ArrayMap r1 = (android.util.ArrayMap) r1
            java.lang.Object r1 = r8.L$1
            java.util.Map r1 = (java.util.Map) r1
            java.lang.Object r1 = r8.L$0
            java.util.List r1 = (java.util.List) r1
            kotlin.ResultKt.throwOnFailure(r0)     // Catch: java.lang.Exception -> L7a
            goto L82
        L3d:
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r0)
            r0 = 0
            return r0
        L44:
            kotlin.ResultKt.throwOnFailure(r0)
            androidx.datastore.core.DataStore r11 = r12.dataStore     // Catch: java.lang.Exception -> L7a
            com.android.wm.shell.desktopmode.data.persistence.DesktopPersistentRepository$addOrUpdateRepository$2 r0 = new com.android.wm.shell.desktopmode.data.persistence.DesktopPersistentRepository$addOrUpdateRepository$2     // Catch: java.lang.Exception -> L7a
            r7 = 0
            r2 = r12
            r5 = r13
            r1 = r14
            r6 = r15
            r3 = r16
            r4 = r17
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)     // Catch: java.lang.Exception -> L7a
            java.lang.Object r1 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r14)     // Catch: java.lang.Exception -> L7a
            r8.L$0 = r1     // Catch: java.lang.Exception -> L7a
            java.lang.Object r1 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r15)     // Catch: java.lang.Exception -> L7a
            r8.L$1 = r1     // Catch: java.lang.Exception -> L7a
            java.lang.Object r1 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r16)     // Catch: java.lang.Exception -> L7a
            r8.L$2 = r1     // Catch: java.lang.Exception -> L7a
            java.lang.Object r1 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r17)     // Catch: java.lang.Exception -> L7a
            r8.L$3 = r1     // Catch: java.lang.Exception -> L7a
            r8.I$0 = r13     // Catch: java.lang.Exception -> L7a
            r8.label = r10     // Catch: java.lang.Exception -> L7a
            java.lang.Object r0 = r11.updateData(r0, r8)     // Catch: java.lang.Exception -> L7a
            if (r0 != r9) goto L82
            return r9
        L7a:
            r0 = move-exception
            java.lang.String r1 = "DesktopPersistenceRepo"
            java.lang.String r2 = "Error in updating desktop mode related data, data is stored in a file named desktop_persistent_repositories.pb"
            android.util.Log.e(r1, r2, r0)
        L82:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.wm.shell.desktopmode.data.persistence.DesktopPersistentRepository.addOrUpdateRepository(int, java.util.List, java.util.Map, android.util.ArrayMap, android.util.ArrayMap, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object getDesktopRepositoryState(int r6, kotlin.coroutines.Continuation r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof com.android.wm.shell.desktopmode.data.persistence.DesktopPersistentRepository.C18661
            if (r0 == 0) goto L13
            r0 = r7
            com.android.wm.shell.desktopmode.data.persistence.DesktopPersistentRepository$getDesktopRepositoryState$1 r0 = (com.android.wm.shell.desktopmode.data.persistence.DesktopPersistentRepository.C18661) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.wm.shell.desktopmode.data.persistence.DesktopPersistentRepository$getDesktopRepositoryState$1 r0 = new com.android.wm.shell.desktopmode.data.persistence.DesktopPersistentRepository$getDesktopRepositoryState$1
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L34
            if (r2 != r4) goto L2e
            int r6 = r0.I$0
            kotlin.ResultKt.throwOnFailure(r7)     // Catch: java.lang.Exception -> L2c
            goto L44
        L2c:
            r5 = move-exception
            goto L55
        L2e:
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r5)
            return r3
        L34:
            kotlin.ResultKt.throwOnFailure(r7)
            kotlinx.coroutines.flow.Flow r5 = r5.dataStoreFlow     // Catch: java.lang.Exception -> L2c
            r0.I$0 = r6     // Catch: java.lang.Exception -> L2c
            r0.label = r4     // Catch: java.lang.Exception -> L2c
            java.lang.Object r7 = kotlinx.coroutines.flow.FlowKt.first(r5, r0)     // Catch: java.lang.Exception -> L2c
            if (r7 != r1) goto L44
            return r1
        L44:
            com.android.wm.shell.desktopmode.data.persistence.DesktopPersistentRepositories r7 = (com.android.wm.shell.desktopmode.data.persistence.DesktopPersistentRepositories) r7     // Catch: java.lang.Exception -> L2c
            java.util.Map r5 = r7.getDesktopRepoByUserMap()     // Catch: java.lang.Exception -> L2c
            java.lang.Integer r6 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r6)     // Catch: java.lang.Exception -> L2c
            java.lang.Object r5 = r5.get(r6)     // Catch: java.lang.Exception -> L2c
            com.android.wm.shell.desktopmode.data.persistence.DesktopRepositoryState r5 = (com.android.wm.shell.desktopmode.data.persistence.DesktopRepositoryState) r5     // Catch: java.lang.Exception -> L2c
            return r5
        L55:
            java.lang.String r6 = "DesktopPersistenceRepo"
            java.lang.String r7 = "Unable to read from datastore"
            android.util.Log.e(r6, r7, r5)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.wm.shell.desktopmode.data.persistence.DesktopPersistentRepository.getDesktopRepositoryState(int, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object getUserDesktopRepositoryMap(kotlin.coroutines.Continuation r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof com.android.wm.shell.desktopmode.data.persistence.DesktopPersistentRepository.C18671
            if (r0 == 0) goto L13
            r0 = r6
            com.android.wm.shell.desktopmode.data.persistence.DesktopPersistentRepository$getUserDesktopRepositoryMap$1 r0 = (com.android.wm.shell.desktopmode.data.persistence.DesktopPersistentRepository.C18671) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.wm.shell.desktopmode.data.persistence.DesktopPersistentRepository$getUserDesktopRepositoryMap$1 r0 = new com.android.wm.shell.desktopmode.data.persistence.DesktopPersistentRepository$getUserDesktopRepositoryMap$1
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L32
            if (r2 != r4) goto L2c
            kotlin.ResultKt.throwOnFailure(r6)     // Catch: java.lang.Exception -> L2a
            goto L40
        L2a:
            r5 = move-exception
            goto L47
        L2c:
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r5)
            return r3
        L32:
            kotlin.ResultKt.throwOnFailure(r6)
            kotlinx.coroutines.flow.Flow r5 = r5.dataStoreFlow     // Catch: java.lang.Exception -> L2a
            r0.label = r4     // Catch: java.lang.Exception -> L2a
            java.lang.Object r6 = kotlinx.coroutines.flow.FlowKt.first(r5, r0)     // Catch: java.lang.Exception -> L2a
            if (r6 != r1) goto L40
            return r1
        L40:
            com.android.wm.shell.desktopmode.data.persistence.DesktopPersistentRepositories r6 = (com.android.wm.shell.desktopmode.data.persistence.DesktopPersistentRepositories) r6     // Catch: java.lang.Exception -> L2a
            java.util.Map r5 = r6.getDesktopRepoByUserMap()     // Catch: java.lang.Exception -> L2a
            return r5
        L47:
            java.lang.String r6 = "DesktopPersistenceRepo"
            java.lang.String r0 = "Unable to read from datastore"
            android.util.Log.e(r6, r0, r5)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.wm.shell.desktopmode.data.persistence.DesktopPersistentRepository.getUserDesktopRepositoryMap(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object readDesktop(int r6, int r7, kotlin.coroutines.Continuation r8) {
        /*
            r5 = this;
            boolean r0 = r8 instanceof com.android.wm.shell.desktopmode.data.persistence.DesktopPersistentRepository.C18681
            if (r0 == 0) goto L13
            r0 = r8
            com.android.wm.shell.desktopmode.data.persistence.DesktopPersistentRepository$readDesktop$1 r0 = (com.android.wm.shell.desktopmode.data.persistence.DesktopPersistentRepository.C18681) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.wm.shell.desktopmode.data.persistence.DesktopPersistentRepository$readDesktop$1 r0 = new com.android.wm.shell.desktopmode.data.persistence.DesktopPersistentRepository$readDesktop$1
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L34
            if (r2 != r4) goto L2e
            int r7 = r0.I$1
            kotlin.ResultKt.throwOnFailure(r8)     // Catch: java.lang.Exception -> L2c
            goto L44
        L2c:
            r5 = move-exception
            goto L4e
        L2e:
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r5)
            return r3
        L34:
            kotlin.ResultKt.throwOnFailure(r8)
            r0.I$0 = r6     // Catch: java.lang.Exception -> L2c
            r0.I$1 = r7     // Catch: java.lang.Exception -> L2c
            r0.label = r4     // Catch: java.lang.Exception -> L2c
            java.lang.Object r8 = r5.getDesktopRepositoryState(r6, r0)     // Catch: java.lang.Exception -> L2c
            if (r8 != r1) goto L44
            return r1
        L44:
            com.android.wm.shell.desktopmode.data.persistence.DesktopRepositoryState r8 = (com.android.wm.shell.desktopmode.data.persistence.DesktopRepositoryState) r8     // Catch: java.lang.Exception -> L2c
            if (r8 == 0) goto L4d
            com.android.wm.shell.desktopmode.data.persistence.Desktop r5 = r8.getDesktopOrThrow(r7)     // Catch: java.lang.Exception -> L2c
            return r5
        L4d:
            return r3
        L4e:
            java.lang.String r6 = "DesktopPersistenceRepo"
            java.lang.String r7 = "Unable to get desktop info from persistent repository"
            android.util.Log.e(r6, r7, r5)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.wm.shell.desktopmode.data.persistence.DesktopPersistentRepository.readDesktop(int, int, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @kotlin.Deprecated
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object removeDesktop(int r6, int r7, kotlin.coroutines.Continuation r8) {
        /*
            r5 = this;
            boolean r0 = r8 instanceof com.android.wm.shell.desktopmode.data.persistence.DesktopPersistentRepository.C18691
            if (r0 == 0) goto L13
            r0 = r8
            com.android.wm.shell.desktopmode.data.persistence.DesktopPersistentRepository$removeDesktop$1 r0 = (com.android.wm.shell.desktopmode.data.persistence.DesktopPersistentRepository.C18691) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.wm.shell.desktopmode.data.persistence.DesktopPersistentRepository$removeDesktop$1 r0 = new com.android.wm.shell.desktopmode.data.persistence.DesktopPersistentRepository$removeDesktop$1
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L30
            if (r2 != r4) goto L2a
            kotlin.ResultKt.throwOnFailure(r8)     // Catch: java.lang.Throwable -> L47
            goto L4f
        L2a:
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r5)
            return r3
        L30:
            kotlin.ResultKt.throwOnFailure(r8)
            androidx.datastore.core.DataStore r5 = r5.dataStore     // Catch: java.lang.Throwable -> L47
            com.android.wm.shell.desktopmode.data.persistence.DesktopPersistentRepository$removeDesktop$2 r8 = new com.android.wm.shell.desktopmode.data.persistence.DesktopPersistentRepository$removeDesktop$2     // Catch: java.lang.Throwable -> L47
            r8.<init>(r6, r7, r3)     // Catch: java.lang.Throwable -> L47
            r0.I$0 = r6     // Catch: java.lang.Throwable -> L47
            r0.I$1 = r7     // Catch: java.lang.Throwable -> L47
            r0.label = r4     // Catch: java.lang.Throwable -> L47
            java.lang.Object r5 = r5.updateData(r8, r0)     // Catch: java.lang.Throwable -> L47
            if (r5 != r1) goto L4f
            return r1
        L47:
            r5 = move-exception
            java.lang.String r6 = "DesktopPersistenceRepo"
            java.lang.String r7 = "Error in removing desktop related data, data is stored in a file named desktop_persistent_repositories.pb"
            android.util.Log.e(r6, r7, r5)
        L4f:
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.wm.shell.desktopmode.data.persistence.DesktopPersistentRepository.removeDesktop(int, int, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object removeUsers(java.util.List<java.lang.Integer> r6, kotlin.coroutines.Continuation r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof com.android.wm.shell.desktopmode.data.persistence.DesktopPersistentRepository.C18711
            if (r0 == 0) goto L13
            r0 = r7
            com.android.wm.shell.desktopmode.data.persistence.DesktopPersistentRepository$removeUsers$1 r0 = (com.android.wm.shell.desktopmode.data.persistence.DesktopPersistentRepository.C18711) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.wm.shell.desktopmode.data.persistence.DesktopPersistentRepository$removeUsers$1 r0 = new com.android.wm.shell.desktopmode.data.persistence.DesktopPersistentRepository$removeUsers$1
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L34
            if (r2 != r4) goto L2e
            java.lang.Object r5 = r0.L$0
            java.util.List r5 = (java.util.List) r5
            kotlin.ResultKt.throwOnFailure(r7)     // Catch: java.lang.Exception -> L4d
            goto L55
        L2e:
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r5)
            return r3
        L34:
            kotlin.ResultKt.throwOnFailure(r7)
            androidx.datastore.core.DataStore r5 = r5.dataStore     // Catch: java.lang.Exception -> L4d
            com.android.wm.shell.desktopmode.data.persistence.DesktopPersistentRepository$removeUsers$2 r7 = new com.android.wm.shell.desktopmode.data.persistence.DesktopPersistentRepository$removeUsers$2     // Catch: java.lang.Exception -> L4d
            r7.<init>(r6, r3)     // Catch: java.lang.Exception -> L4d
            java.lang.Object r6 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r6)     // Catch: java.lang.Exception -> L4d
            r0.L$0 = r6     // Catch: java.lang.Exception -> L4d
            r0.label = r4     // Catch: java.lang.Exception -> L4d
            java.lang.Object r5 = r5.updateData(r7, r0)     // Catch: java.lang.Exception -> L4d
            if (r5 != r1) goto L55
            return r1
        L4d:
            r5 = move-exception
            java.lang.String r6 = "DesktopPersistenceRepo"
            java.lang.String r7 = "Error in removing user related data, data is stored in a file named desktop_persistent_repositories.pb"
            android.util.Log.e(r6, r7, r5)
        L55:
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.wm.shell.desktopmode.data.persistence.DesktopPersistentRepository.removeUsers(java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final DesktopTask createDesktopTask(int i, DesktopTaskState desktopTaskState, DesktopTaskTilingState desktopTaskTilingState, android.graphics.Rect rect, android.graphics.Rect rect2) {
            DesktopTask.Builder taskBounds = DesktopTask.newBuilder().setTaskId(i).setDesktopTaskState(desktopTaskState).setDesktopTaskTilingState(desktopTaskTilingState).setTaskBounds(toRectProto(rect));
            if (!rect2.isEmpty()) {
                taskBounds.setBoundsBeforeSnapOrMaximize(toRectProto(rect2));
            }
            return taskBounds.build();
        }

        public static /* synthetic */ DesktopTask createDesktopTask$default(Companion companion, int i, DesktopTaskState desktopTaskState, DesktopTaskTilingState desktopTaskTilingState, android.graphics.Rect rect, android.graphics.Rect rect2, int i2, Object obj) {
            if ((i2 & 2) != 0) {
                desktopTaskState = DesktopTaskState.VISIBLE;
            }
            DesktopTaskState desktopTaskState2 = desktopTaskState;
            if ((i2 & 4) != 0) {
                desktopTaskTilingState = DesktopTaskTilingState.NONE;
            }
            return companion.createDesktopTask(i, desktopTaskState2, desktopTaskTilingState, rect, rect2);
        }

        private final DesktopTaskTilingState getTilingStateForTask(int i, Integer num, Integer num2) {
            return (num != null && i == num.intValue()) ? DesktopTaskTilingState.LEFT : (num2 != null && i == num2.intValue()) ? DesktopTaskTilingState.RIGHT : DesktopTaskTilingState.NONE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final RectF.Builder toRectFProto(android.graphics.RectF rectF) {
            return RectF.newBuilder().setLeft(rectF.left).setTop(rectF.top).setRight(rectF.right).setBottom(rectF.bottom);
        }

        private final Rect.Builder toRectProto(android.graphics.Rect rect) {
            return Rect.newBuilder().setLeft(rect.left).setTop(rect.top).setRight(rect.right).setBottom(rect.bottom);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final Desktop.Builder updateTaskStates(Desktop.Builder builder, ArraySet<Integer> arraySet, ArraySet<Integer> arraySet2, ArrayList<Integer> arrayList, Integer num, Integer num2, Map<Integer, android.graphics.Rect> map, Map<Integer, android.graphics.Rect> map2) {
            builder.clearTasksByTaskId();
            if (arrayList.size() > arraySet2.size() + arraySet.size() && arraySet.isEmpty()) {
                ArrayList arrayList2 = new ArrayList();
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Integer num3 = arrayList.get(i);
                    i++;
                    if (!arraySet2.contains(Integer.valueOf(num3.intValue()))) {
                        arrayList2.add(num3);
                    }
                }
                arraySet.addAll(arrayList2);
            }
            int iMapCapacity = MapsKt__MapsJVMKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(arraySet, 10));
            if (iMapCapacity < 16) {
                iMapCapacity = 16;
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap(iMapCapacity);
            for (Object obj : arraySet) {
                Integer num4 = (Integer) obj;
                Companion companion = DesktopPersistentRepository.Companion;
                num4.getClass();
                int iIntValue = num4.intValue();
                DesktopTaskState desktopTaskState = DesktopTaskState.VISIBLE;
                DesktopTaskTilingState tilingStateForTask = companion.getTilingStateForTask(num4.intValue(), num, num2);
                android.graphics.Rect rect = map.get(num4);
                if (rect == null) {
                    rect = new android.graphics.Rect();
                }
                android.graphics.Rect rect2 = map2.get(num4);
                if (rect2 == null) {
                    rect2 = new android.graphics.Rect();
                }
                linkedHashMap.put(obj, companion.createDesktopTask(iIntValue, desktopTaskState, tilingStateForTask, rect, rect2));
            }
            builder.putAllTasksByTaskId(linkedHashMap);
            int iMapCapacity2 = MapsKt__MapsJVMKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(arraySet2, 10));
            LinkedHashMap linkedHashMap2 = new LinkedHashMap(iMapCapacity2 >= 16 ? iMapCapacity2 : 16);
            for (Object obj2 : arraySet2) {
                Integer num5 = (Integer) obj2;
                Companion companion2 = DesktopPersistentRepository.Companion;
                num5.getClass();
                int iIntValue2 = num5.intValue();
                DesktopTaskState desktopTaskState2 = DesktopTaskState.MINIMIZED;
                android.graphics.Rect rect3 = map.get(num5);
                if (rect3 == null) {
                    rect3 = new android.graphics.Rect();
                }
                android.graphics.Rect rect4 = rect3;
                android.graphics.Rect rect5 = map2.get(num5);
                if (rect5 == null) {
                    rect5 = new android.graphics.Rect();
                }
                linkedHashMap2.put(obj2, createDesktopTask$default(companion2, iIntValue2, desktopTaskState2, null, rect4, rect5, 4, null));
            }
            builder.putAllTasksByTaskId(linkedHashMap2);
            return builder;
        }

        public static /* synthetic */ Desktop.Builder updateTaskStates$default(Companion companion, Desktop.Builder builder, ArraySet arraySet, ArraySet arraySet2, ArrayList arrayList, Integer num, Integer num2, Map map, Map map2, int i, Object obj) {
            return companion.updateTaskStates(builder, arraySet, arraySet2, arrayList, num, num2, (i & 32) != 0 ? new LinkedHashMap() : map, (i & 64) != 0 ? new LinkedHashMap() : map2);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final Desktop.Builder updateUniqueDisplayId(Desktop.Builder builder, String str) {
            if (str != null) {
                builder.setUniqueDisplayId(str);
            }
            return builder;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final Desktop.Builder updateZOrder(Desktop.Builder builder, ArrayList<Integer> arrayList) {
            builder.clearZOrderedTasks();
            builder.addAllZOrderedTasks(arrayList);
            return builder;
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class DesktopPersistentRepositoriesSerializer implements Serializer {
            public static final DesktopPersistentRepositoriesSerializer INSTANCE = new DesktopPersistentRepositoriesSerializer();
            private static final DesktopPersistentRepositories defaultValue = DesktopPersistentRepositories.getDefaultInstance();

            private DesktopPersistentRepositoriesSerializer() {
            }

            @Override // androidx.datastore.core.Serializer
            public Object readFrom(InputStream inputStream, Continuation continuation) throws CorruptionException {
                try {
                    DesktopPersistentRepositories from = DesktopPersistentRepositories.parseFrom(inputStream);
                    from.getClass();
                    return from;
                } catch (InvalidProtocolBufferException e) {
                    throw new CorruptionException("Cannot read proto.", e);
                }
            }

            @Override // androidx.datastore.core.Serializer
            public DesktopPersistentRepositories getDefaultValue() {
                return defaultValue;
            }

            @Override // androidx.datastore.core.Serializer
            public Object writeTo(DesktopPersistentRepositories desktopPersistentRepositories, OutputStream outputStream, Continuation continuation) {
                desktopPersistentRepositories.writeTo(outputStream);
                return Unit.INSTANCE;
            }
        }

        private Companion() {
        }
    }

    public DesktopPersistentRepository(DataStore dataStore) {
        this.dataStore = dataStore;
        this.dataStoreFlow = FlowKt.m11148catch(dataStore.getData(), new DesktopPersistentRepository$dataStoreFlow$1(null));
    }
}
