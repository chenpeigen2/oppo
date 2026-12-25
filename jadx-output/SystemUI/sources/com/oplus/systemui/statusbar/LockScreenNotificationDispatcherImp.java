package com.oplus.systemui.statusbar;

import android.content.Context;
import android.service.notification.StatusBarNotification;
import com.android.systemui.DependencyEx;
import com.android.systemui.media.MediaSeedlingControlEx;
import com.android.systemui.statusbar.LockScreenNotificationDispatcher;
import com.android.systemui.statusbar.notification.collection.GroupEntry;
import com.android.systemui.statusbar.notification.collection.ListEntry;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.collection.NotificationResolverEx;
import com.android.systemui.statusbar.notification.collection.PipelineEntry;
import com.oplus.systemui.notification.lockscreen.notification.CapsuleNotificationViewModel;
import com.oplus.systemui.utils.OplusContrastColorUtil;
import dagger.Lazy;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class LockScreenNotificationDispatcherImp extends LockScreenNotificationDispatcher {
    public static final Companion Companion = new Companion();
    private static final String TAG = "LockScreenNotificationDispatcherImp";
    private final MutableStateFlow _lockScreenNotificationIconData;
    private final Lazy capsuleNotificationViewModel;
    private final kotlin.Lazy colorUtil$delegate;
    private final Context context;
    private final CopyOnWriteArrayList<ListEntryWrapper> entrys;
    private final Lazy keyguardMediaController;
    private final Object lock;
    public final NotificationResolverEx mNotificationResolverEx;
    private final CoroutineScope mainScope;
    private final MediaSeedlingControlEx mediaSeedlingControlEx;
    private final List<LockScreenNotificationDispatcher.LockScreenNotificationObserver> observers;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.statusbar.LockScreenNotificationDispatcherImp$addMediaNotificationIconIfNeed$1, reason: invalid class name */
    final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        int I$1;
        int I$2;
        int I$3;
        int I$4;
        int I$5;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return LockScreenNotificationDispatcherImp.this.addMediaNotificationIconIfNeed(null, 0, this);
        }
    }

    public LockScreenNotificationDispatcherImp(Context context, Lazy lazy, MediaSeedlingControlEx mediaSeedlingControlEx, Lazy lazy2) {
        super(context);
        this.context = context;
        this.keyguardMediaController = lazy;
        this.mediaSeedlingControlEx = mediaSeedlingControlEx;
        this.capsuleNotificationViewModel = lazy2;
        this.observers = new ArrayList();
        this.entrys = new CopyOnWriteArrayList<>();
        this.lock = new Object();
        this.mainScope = CoroutineScopeKt.MainScope();
        this.mNotificationResolverEx = (NotificationResolverEx) DependencyEx.sDependency.getDependency(NotificationResolverEx.class);
        LockScreenNotificationDispatcherImp$$ExternalSyntheticLambda0 lockScreenNotificationDispatcherImp$$ExternalSyntheticLambda0 = new LockScreenNotificationDispatcherImp$$ExternalSyntheticLambda0();
        lockScreenNotificationDispatcherImp$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.colorUtil$delegate = LazyKt__LazyJVMKt.lazy(lockScreenNotificationDispatcherImp$$ExternalSyntheticLambda0);
        this._lockScreenNotificationIconData = StateFlowKt.MutableStateFlow(new ArrayList());
    }

    /* JADX WARN: Code restructure failed: missing block: B:122:0x0298, code lost:
    
        if (r1 == r3) goto L123;
     */
    /* JADX WARN: Code restructure failed: missing block: B:123:0x029a, code lost:
    
        return r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x00bb, code lost:
    
        if (r19.addMediaNotificationIconIfNeed(r9, r4, r2) == r3) goto L123;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Path cross not found for [B:136:0x02e8, B:141:0x02fd], limit reached: 158 */
    /* JADX WARN: Removed duplicated region for block: B:143:0x0300  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x0309  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x030c  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x0315  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x035d A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001a  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:108:0x0246 -> B:149:0x0358). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:122:0x0298 -> B:124:0x029b). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:129:0x02bc -> B:130:0x02bd). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object access$getNotificationIconList(com.oplus.systemui.statusbar.LockScreenNotificationDispatcherImp r19, java.util.List r20, kotlin.coroutines.jvm.internal.ContinuationImpl r21) {
        /*
            Method dump skipped, instructions count: 862
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.statusbar.LockScreenNotificationDispatcherImp.access$getNotificationIconList(com.oplus.systemui.statusbar.LockScreenNotificationDispatcherImp, java.util.List, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    public static final int access$listIsChange(LockScreenNotificationDispatcherImp lockScreenNotificationDispatcherImp, List list) {
        NotificationEntry representativeEntry;
        StatusBarNotification sbn;
        if (lockScreenNotificationDispatcherImp.entrys.size() != list.size()) {
            return 2;
        }
        if (lockScreenNotificationDispatcherImp.entrys.size() != 0) {
            int size = lockScreenNotificationDispatcherImp.entrys.size();
            for (int i = 0; i < size; i++) {
                if (!Intrinsics.areEqual(lockScreenNotificationDispatcherImp.entrys.get(i).getListEntry(), list.get(i))) {
                    return 1;
                }
                Long postTime = lockScreenNotificationDispatcherImp.entrys.get(i).getPostTime();
                ListEntry listEntryAsListEntry = ((PipelineEntry) list.get(i)).asListEntry();
                if (!Intrinsics.areEqual(postTime, (listEntryAsListEntry == null || (representativeEntry = listEntryAsListEntry.getRepresentativeEntry()) == null || (sbn = representativeEntry.getSbn()) == null) ? null : Long.valueOf(sbn.getPostTime())) || (list.get(i) instanceof GroupEntry)) {
                    return 1;
                }
            }
        }
        return 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0147  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x014c  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:41:0x0137 -> B:42:0x013d). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:52:0x0170 -> B:53:0x0180). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object addMediaNotificationIconIfNeed(java.util.List r20, int r21, kotlin.coroutines.jvm.internal.ContinuationImpl r22) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 399
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.statusbar.LockScreenNotificationDispatcherImp.addMediaNotificationIconIfNeed(java.util.List, int, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    public final Lazy getCapsuleNotificationViewModel() {
        return this.capsuleNotificationViewModel;
    }

    public final OplusContrastColorUtil getColorUtil() {
        return (OplusContrastColorUtil) this.colorUtil$delegate.getValue();
    }

    public final Context getContext() {
        return this.context;
    }

    public final Lazy getKeyguardMediaController() {
        return this.keyguardMediaController;
    }

    @Override // com.android.systemui.statusbar.LockScreenNotificationDispatcher
    public StateFlow getLockScreenNotificationIconData() {
        return this._lockScreenNotificationIconData;
    }

    public final MediaSeedlingControlEx getMediaSeedlingControlEx() {
        return this.mediaSeedlingControlEx;
    }

    @Override // com.android.systemui.statusbar.LockScreenNotificationDispatcher
    public List<PipelineEntry> getNotificationListOnKg() {
        CopyOnWriteArrayList<ListEntryWrapper> copyOnWriteArrayList = this.entrys;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(copyOnWriteArrayList, 10));
        Iterator<T> it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            arrayList.add(((ListEntryWrapper) it.next()).getListEntry());
        }
        return arrayList;
    }

    @Override // com.android.systemui.statusbar.LockScreenNotificationDispatcher
    public boolean registerObserver(LockScreenNotificationDispatcher.LockScreenNotificationObserver lockScreenNotificationObserver) {
        synchronized (this.lock) {
            if (this.observers.contains(lockScreenNotificationObserver)) {
                return false;
            }
            this.observers.add(lockScreenNotificationObserver);
            return true;
        }
    }

    @Override // com.android.systemui.statusbar.LockScreenNotificationDispatcher
    public boolean unregisterObserver(LockScreenNotificationDispatcher.LockScreenNotificationObserver lockScreenNotificationObserver) {
        synchronized (this.lock) {
            if (!this.observers.contains(lockScreenNotificationObserver)) {
                return false;
            }
            this.observers.remove(lockScreenNotificationObserver);
            return true;
        }
    }

    @Override // com.android.systemui.statusbar.LockScreenNotificationDispatcher
    public final void updateNotificationListOnKg() {
        synchronized (this.lock) {
            BuildersKt.launch$default(this.mainScope, null, null, new LockScreenNotificationDispatcherImp$updateNotificationListOnKg$2$1(this, null), 3);
            CapsuleNotificationViewModel capsuleNotificationViewModel = (CapsuleNotificationViewModel) this.capsuleNotificationViewModel.get();
            if (capsuleNotificationViewModel != null) {
                capsuleNotificationViewModel.refreshCapsuleDataByMedia();
            }
        }
    }

    @Override // com.android.systemui.statusbar.LockScreenNotificationDispatcher
    public void updateNotificationListOnKg(List<? extends PipelineEntry> list) {
        synchronized (this.lock) {
            BuildersKt.launch$default(this.mainScope, null, null, new LockScreenNotificationDispatcherImp$updateNotificationListOnKg$1$1(this, new ArrayList(list), null), 3);
        }
    }
}
