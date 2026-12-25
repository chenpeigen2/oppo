package com.android.wm.shell.bubbles;

import android.annotation.SuppressLint;
import android.content.LocusId;
import android.content.pm.LauncherApps;
import android.content.pm.UserInfo;
import android.util.SparseArray;
import com.android.internal.annotations.VisibleForTesting;
import com.android.wm.shell.bubbles.Bubbles;
import com.android.wm.shell.bubbles.storage.BubbleEntity;
import com.android.wm.shell.bubbles.storage.BubblePersistentRepository;
import com.android.wm.shell.bubbles.storage.BubbleVolatileRepository;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.shared.annotations.ShellBackgroundThread;
import com.android.wm.shell.shared.annotations.ShellMainThread;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class BubbleDataRepository {
    private final Executor bgExecutor;
    private Bubbles.BubbleMetadataFlagListener bubbleMetadataFlagListener;
    private final CoroutineScope coroutineScope = CoroutineScopeKt.CoroutineScope(Dispatchers.getIO().plus(SupervisorKt.SupervisorJob(null)));
    private Job job;
    private final LauncherApps launcherApps;
    private final ShellExecutor mainExecutor;
    private final BubblePersistentRepository persistentRepository;
    private final BubbleVolatileRepository volatileRepository;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.wm.shell.bubbles.BubbleDataRepository$loadBubbles$1, reason: invalid class name */
    /* loaded from: classes7.dex */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ Function1 $cb;
        final /* synthetic */ List<Integer> $currentUsers;
        final /* synthetic */ int $userId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(List<Integer> list, int i, Function1 function1, Continuation continuation) {
            super(2, continuation);
            this.$currentUsers = list;
            this.$userId = i;
            this.$cb = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return BubbleDataRepository.this.new AnonymousClass1(this.$currentUsers, this.$userId, this.$cb, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Removed duplicated region for block: B:44:0x0168  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r20) {
            /*
                Method dump skipped, instructions count: 392
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.wm.shell.bubbles.BubbleDataRepository.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.wm.shell.bubbles.BubbleDataRepository$persistToDisk$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes7.dex */
    final class C17831 extends SuspendLambda implements Function2 {
        final /* synthetic */ SparseArray<List<BubbleEntity>> $entitiesByUser;
        final /* synthetic */ Job $prev;
        int label;
        final /* synthetic */ BubbleDataRepository this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C17831(Job job, BubbleDataRepository bubbleDataRepository, SparseArray<List<BubbleEntity>> sparseArray, Continuation continuation) {
            super(2, continuation);
            this.$prev = job;
            this.this$0 = bubbleDataRepository;
            this.$entitiesByUser = sparseArray;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new C17831(this.$prev, this.this$0, this.$entitiesByUser, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((C17831) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:16:0x0033, code lost:
        
            if (kotlinx.coroutines.YieldKt.yield(r4) == r0) goto L17;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r5) {
            /*
                r4 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r4.label
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L1d
                if (r1 == r3) goto L19
                if (r1 != r2) goto L12
                kotlin.ResultKt.throwOnFailure(r5)
                goto L36
            L12:
                java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
                okio.Path$$ExternalSyntheticBUOutline0.m$1(r4)
                r4 = 0
                return r4
            L19:
                kotlin.ResultKt.throwOnFailure(r5)
                goto L2d
            L1d:
                kotlin.ResultKt.throwOnFailure(r5)
                kotlinx.coroutines.Job r5 = r4.$prev
                if (r5 == 0) goto L2d
                r4.label = r3
                java.lang.Object r5 = kotlinx.coroutines.JobKt.cancelAndJoin(r5, r4)
                if (r5 != r0) goto L2d
                goto L35
            L2d:
                r4.label = r2
                java.lang.Object r5 = kotlinx.coroutines.YieldKt.yield(r4)
                if (r5 != r0) goto L36
            L35:
                return r0
            L36:
                com.android.wm.shell.bubbles.BubbleDataRepository r5 = r4.this$0
                com.android.wm.shell.bubbles.storage.BubblePersistentRepository r5 = com.android.wm.shell.bubbles.BubbleDataRepository.access$getPersistentRepository$p(r5)
                android.util.SparseArray<java.util.List<com.android.wm.shell.bubbles.storage.BubbleEntity>> r4 = r4.$entitiesByUser
                r5.persistsToDisk(r4)
                kotlin.Unit r4 = kotlin.Unit.INSTANCE
                return r4
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.wm.shell.bubbles.BubbleDataRepository.C17831.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public BubbleDataRepository(LauncherApps launcherApps, @ShellMainThread ShellExecutor shellExecutor, @ShellBackgroundThread Executor executor, BubblePersistentRepository bubblePersistentRepository) {
        this.launcherApps = launcherApps;
        this.mainExecutor = shellExecutor;
        this.bgExecutor = executor;
        this.persistentRepository = bubblePersistentRepository;
        this.volatileRepository = new BubbleVolatileRepository(launcherApps);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void persistToDisk$default(BubbleDataRepository bubbleDataRepository, SparseArray sparseArray, int i, Object obj) {
        if ((i & 1) != 0) {
            sparseArray = bubbleDataRepository.volatileRepository.getBubbles();
        }
        bubbleDataRepository.persistToDisk(sparseArray);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1, types: [com.android.wm.shell.bubbles.storage.BubbleEntity] */
    private final List<BubbleEntity> transform(List<? extends Bubble> list) {
        ArrayList arrayList = new ArrayList();
        for (Bubble bubble : list) {
            int identifier = bubble.getUser().getIdentifier();
            String packageName = bubble.getPackageName();
            String metadataShortcutId = bubble.getMetadataShortcutId();
            if (metadataShortcutId != null) {
                String key = bubble.getKey();
                int rawDesiredHeight = bubble.getRawDesiredHeight();
                int rawDesiredHeightResId = bubble.getRawDesiredHeightResId();
                String title = bubble.getTitle();
                int taskId = bubble.getTaskId();
                LocusId locusId = bubble.getLocusId();
                bubbleEntity = new BubbleEntity(identifier, packageName, metadataShortcutId, key, rawDesiredHeight, rawDesiredHeightResId, title, taskId, locusId != null ? locusId.getId() : null, bubble.isDismissable());
            }
            if (bubbleEntity != null) {
                arrayList.add(bubbleEntity);
            }
        }
        return arrayList;
    }

    public final void addBubble(int i, Bubble bubble) {
        addBubbles(i, CollectionsKt__CollectionsJVMKt.listOf(bubble));
    }

    public final void addBubbles(int i, List<? extends Bubble> list) {
        List<BubbleEntity> listTransform = transform(list);
        this.volatileRepository.addBubbles(i, listTransform);
        if (listTransform.isEmpty()) {
            return;
        }
        persistToDisk$default(this, null, 1, null);
    }

    @VisibleForTesting
    public final SparseArray<List<BubbleEntity>> filterForActiveUsersAndPersist(List<Integer> list, SparseArray<List<BubbleEntity>> sparseArray) {
        SparseArray<List<BubbleEntity>> sparseArray2 = new SparseArray<>();
        int size = sparseArray.size();
        boolean z = false;
        for (int i = 0; i < size; i++) {
            int iKeyAt = sparseArray.keyAt(i);
            if (list.contains(Integer.valueOf(iKeyAt))) {
                ArrayList arrayList = new ArrayList();
                for (BubbleEntity bubbleEntity : sparseArray.get(iKeyAt)) {
                    if (list.contains(Integer.valueOf(bubbleEntity.getUserId()))) {
                        arrayList.add(bubbleEntity);
                    } else {
                        z = true;
                    }
                }
                if (!arrayList.isEmpty()) {
                    sparseArray2.put(iKeyAt, arrayList);
                }
            } else {
                z = true;
            }
        }
        if (!z) {
            return sparseArray;
        }
        persistToDisk(sparseArray2);
        return sparseArray2;
    }

    @SuppressLint({"WrongConstant"})
    public final Job loadBubbles(int i, List<Integer> list, Function1 function1) {
        return BuildersKt.launch$default(this.coroutineScope, null, null, new AnonymousClass1(list, i, function1, null), 3);
    }

    @VisibleForTesting
    public final void persistToDisk(SparseArray<List<BubbleEntity>> sparseArray) {
        this.job = BuildersKt.launch$default(this.coroutineScope, null, null, new C17831(this.job, this, sparseArray, null), 3);
    }

    public final void removeBubbles(int i, List<? extends Bubble> list) {
        List<BubbleEntity> listTransform = transform(list);
        this.volatileRepository.removeBubbles(i, listTransform);
        if (listTransform.isEmpty()) {
            return;
        }
        persistToDisk$default(this, null, 1, null);
    }

    public final void removeBubblesForUser(int i, int i2) {
        if (this.volatileRepository.removeBubblesForUser(i, i2)) {
            persistToDisk$default(this, null, 1, null);
        }
    }

    public final void sanitizeBubbles(List<? extends UserInfo> list) {
        List<? extends UserInfo> list2 = list;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
        Iterator<T> it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(Integer.valueOf(((UserInfo) it.next()).id));
        }
        if (this.volatileRepository.sanitizeBubbles(arrayList)) {
            persistToDisk$default(this, null, 1, null);
        }
    }

    public final void setSuppressionChangedListener(Bubbles.BubbleMetadataFlagListener bubbleMetadataFlagListener) {
        this.bubbleMetadataFlagListener = bubbleMetadataFlagListener;
    }
}
