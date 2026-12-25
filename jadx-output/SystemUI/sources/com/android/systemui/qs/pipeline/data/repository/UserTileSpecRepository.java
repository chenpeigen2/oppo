package com.android.systemui.qs.pipeline.data.repository;

import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import com.android.personalcontext.ace.visualizer.templates.message.MessageTemplateData$$ExternalSyntheticOutline0;
import com.android.systemui.qs.pipeline.data.model.RestoreData;
import com.android.systemui.qs.pipeline.shared.TileSpec;
import com.android.systemui.qs.pipeline.shared.TilesUpgradePath;
import com.android.systemui.qs.pipeline.shared.logging.QSPipelineLogger;
import com.android.systemui.user.data.repository.UserRepository;
import com.android.systemui.user.domain.interactor.HeadlessSystemUserMode;
import com.android.systemui.util.settings.SecureSettings;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.channels.Channel;
import kotlinx.coroutines.channels.ChannelKt;
import kotlinx.coroutines.channels.ReceiveChannel;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.SharedFlowKt;
import kotlinx.coroutines.flow.StateFlow;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class UserTileSpecRepository {
    public static final Companion Companion = new Companion();
    private static final String DELIMITER = ",";
    private static final String SETTING = "sysui_qs_tiles";
    public StateFlow _tiles;
    private final Channel _tilesUpgradePath;
    private final CoroutineScope applicationScope;
    private final CoroutineDispatcher backgroundDispatcher;
    private final MutableSharedFlow changeEvents;
    private final DefaultTilesRepository defaultTilesRepository;
    private final HeadlessSystemUserMode hsum;
    private final IQsSettingInitialStateRepository initialStateRepository;
    public boolean isHeadlessSystemUser;
    private final QSPipelineLogger logger;
    private final SecureSettings secureSettings;
    private final ReceiveChannel tilesUpgradePath;
    public final int userId;
    private final UserRepository userRepository;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class AddTile implements ChangeAction {
        public final int position;
        private final TileSpec tileSpec;

        public AddTile(TileSpec tileSpec, int i) {
            this.tileSpec = tileSpec;
            this.position = i;
        }

        @Override // com.android.systemui.qs.pipeline.data.repository.UserTileSpecRepository.ChangeAction
        public List<TileSpec> apply(List<? extends TileSpec> list) {
            List<TileSpec> mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) list);
            if (!mutableList.contains(this.tileSpec)) {
                int i = this.position;
                if (i >= 0 && i < mutableList.size()) {
                    mutableList.add(i, this.tileSpec);
                    return mutableList;
                }
                mutableList.add(this.tileSpec);
            }
            return mutableList;
        }

        public final TileSpec component1() {
            return this.tileSpec;
        }

        public final AddTile copy(TileSpec tileSpec, int i) {
            return new AddTile(tileSpec, i);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof AddTile)) {
                return false;
            }
            AddTile addTile = (AddTile) obj;
            return Intrinsics.areEqual(this.tileSpec, addTile.tileSpec) && this.position == addTile.position;
        }

        public final int getPosition() {
            return this.position;
        }

        public final TileSpec getTileSpec() {
            return this.tileSpec;
        }

        public final int hashCode() {
            return Integer.hashCode(this.position) + (this.tileSpec.hashCode() * 31);
        }

        public String toString() {
            return "AddTile(tileSpec=" + this.tileSpec + ", position=" + this.position + ")";
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface ChangeAction {
        List<TileSpec> apply(List<? extends TileSpec> list);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public final class ChangeTiles implements ChangeAction {
        private final List<TileSpec> newTiles;

        /* JADX WARN: Multi-variable type inference failed */
        public ChangeTiles(List<? extends TileSpec> list) {
            this.newTiles = list;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.android.systemui.qs.pipeline.data.repository.UserTileSpecRepository.ChangeAction
        public List<TileSpec> apply(List<? extends TileSpec> list) {
            List<TileSpec> list2 = this.newTiles;
            ArrayList arrayList = new ArrayList();
            for (Object obj : list2) {
                if (!(((TileSpec) obj) instanceof TileSpec.Invalid)) {
                    arrayList.add(obj);
                }
            }
            return !arrayList.isEmpty() ? arrayList : list;
        }

        public final List<TileSpec> component1() {
            return this.newTiles;
        }

        public final ChangeTiles copy(List<? extends TileSpec> list) {
            return new ChangeTiles(list);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof ChangeTiles) && Intrinsics.areEqual(this.newTiles, ((ChangeTiles) obj).newTiles);
        }

        public final List<TileSpec> getNewTiles() {
            return this.newTiles;
        }

        public final int hashCode() {
            return this.newTiles.hashCode();
        }

        public String toString() {
            return MessageTemplateData$$ExternalSyntheticOutline0.m("ChangeTiles(newTiles=", this.newTiles, ")");
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final List<TileSpec> oplusReconcileTiles(List<? extends TileSpec> list, Set<? extends TileSpec> set, RestoreData restoreData) {
            List<TileSpec> mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) CollectionsKt___CollectionsKt.distinct(CollectionsKt___CollectionsKt.plus((Collection) restoreData.getRestoredTiles(), (Iterable) list)));
            ArrayList arrayList = new ArrayList();
            for (Object obj : set) {
                if (!restoreData.getRestoredAutoAddedTiles().contains((TileSpec) obj)) {
                    arrayList.add(obj);
                }
            }
            ArrayList arrayList2 = new ArrayList();
            int size = arrayList.size();
            int i = 0;
            int i2 = 0;
            while (i2 < size) {
                Object obj2 = arrayList.get(i2);
                i2++;
                TileSpec tileSpec = (TileSpec) obj2;
                if (list.contains(tileSpec) && !restoreData.getRestoredTiles().contains(tileSpec)) {
                    arrayList2.add(obj2);
                }
            }
            ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList2, 10));
            int size2 = arrayList2.size();
            while (i < size2) {
                Object obj3 = arrayList2.get(i);
                i++;
                TileSpec tileSpec2 = (TileSpec) obj3;
                arrayList3.add(TuplesKt.to(tileSpec2, Integer.valueOf(list.indexOf(tileSpec2))));
            }
            for (Pair pair : CollectionsKt___CollectionsKt.sortedWith(arrayList3, new UserTileSpecRepository$Companion$reconcileTiles$$inlined$sortedBy$1(1))) {
                TileSpec tileSpec3 = (TileSpec) pair.component1();
                int iIntValue = ((Number) pair.component2()).intValue();
                if (iIntValue > mutableList.size()) {
                    mutableList.add(tileSpec3);
                } else {
                    mutableList.add(iIntValue, tileSpec3);
                }
            }
            return mutableList;
        }

        public final List<TileSpec> reconcileTiles(List<? extends TileSpec> list, Set<? extends TileSpec> set, RestoreData restoreData) {
            List<TileSpec> listOplusReconcileTiles = oplusReconcileTiles(list, set, restoreData);
            if (!listOplusReconcileTiles.isEmpty()) {
                return listOplusReconcileTiles;
            }
            List<TileSpec> mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) restoreData.getRestoredTiles());
            ArrayList arrayList = new ArrayList();
            for (Object obj : set) {
                if (!restoreData.getRestoredAutoAddedTiles().contains((TileSpec) obj)) {
                    arrayList.add(obj);
                }
            }
            ArrayList arrayList2 = new ArrayList();
            int size = arrayList.size();
            int i = 0;
            int i2 = 0;
            while (i2 < size) {
                Object obj2 = arrayList.get(i2);
                i2++;
                TileSpec tileSpec = (TileSpec) obj2;
                if (list.contains(tileSpec) && !restoreData.getRestoredTiles().contains(tileSpec)) {
                    arrayList2.add(obj2);
                }
            }
            ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList2, 10));
            int size2 = arrayList2.size();
            int i3 = 0;
            while (i3 < size2) {
                Object obj3 = arrayList2.get(i3);
                i3++;
                TileSpec tileSpec2 = (TileSpec) obj3;
                arrayList3.add(TuplesKt.to(tileSpec2, Integer.valueOf(list.indexOf(tileSpec2))));
            }
            for (Object obj4 : CollectionsKt___CollectionsKt.sortedWith(arrayList3, new UserTileSpecRepository$Companion$reconcileTiles$$inlined$sortedBy$1(0))) {
                int i4 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                    throw null;
                }
                Pair pair = (Pair) obj4;
                TileSpec tileSpec3 = (TileSpec) pair.component1();
                int iIntValue = ((Number) pair.component2()).intValue() + i;
                if (iIntValue > mutableList.size()) {
                    mutableList.add(tileSpec3);
                } else {
                    mutableList.add(iIntValue, tileSpec3);
                }
                i = i4;
            }
            return mutableList;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface Factory {
        UserTileSpecRepository create(int i);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public final class PackageRemoved implements ChangeAction {
        private final String packageName;

        public PackageRemoved(String str) {
            this.packageName = str;
        }

        @Override // com.android.systemui.qs.pipeline.data.repository.UserTileSpecRepository.ChangeAction
        public List<TileSpec> apply(List<? extends TileSpec> list) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                TileSpec tileSpec = (TileSpec) obj;
                if (!(tileSpec instanceof TileSpec.CustomTileSpec) || !Intrinsics.areEqual(((TileSpec.CustomTileSpec) tileSpec).getComponentName().getPackageName(), this.packageName)) {
                    arrayList.add(obj);
                }
            }
            return arrayList;
        }

        public final String component1() {
            return this.packageName;
        }

        public final PackageRemoved copy(String str) {
            return new PackageRemoved(str);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof PackageRemoved) && Intrinsics.areEqual(this.packageName, ((PackageRemoved) obj).packageName);
        }

        public final String getPackageName() {
            return this.packageName;
        }

        public final int hashCode() {
            return this.packageName.hashCode();
        }

        public String toString() {
            return Bundler$$ExternalSyntheticOutline0.m("PackageRemoved(packageName=", this.packageName, ")");
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public final class PrependDefault implements ChangeAction {
        private final List<TileSpec> defaultTiles;

        /* JADX WARN: Multi-variable type inference failed */
        public PrependDefault(List<? extends TileSpec> list) {
            this.defaultTiles = list;
        }

        @Override // com.android.systemui.qs.pipeline.data.repository.UserTileSpecRepository.ChangeAction
        public List<TileSpec> apply(List<? extends TileSpec> list) {
            return CollectionsKt___CollectionsKt.plus((Collection) this.defaultTiles, (Iterable) list);
        }

        public final List<TileSpec> component1() {
            return this.defaultTiles;
        }

        public final PrependDefault copy(List<? extends TileSpec> list) {
            return new PrependDefault(list);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof PrependDefault) && Intrinsics.areEqual(this.defaultTiles, ((PrependDefault) obj).defaultTiles);
        }

        public final List<TileSpec> getDefaultTiles() {
            return this.defaultTiles;
        }

        public final int hashCode() {
            return this.defaultTiles.hashCode();
        }

        public String toString() {
            return MessageTemplateData$$ExternalSyntheticOutline0.m("PrependDefault(defaultTiles=", this.defaultTiles, ")");
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class RemoveTiles implements ChangeAction {
        private final Collection<TileSpec> tileSpecs;

        /* JADX WARN: Multi-variable type inference failed */
        public RemoveTiles(Collection<? extends TileSpec> collection) {
            this.tileSpecs = collection;
        }

        @Override // com.android.systemui.qs.pipeline.data.repository.UserTileSpecRepository.ChangeAction
        public List<TileSpec> apply(List<? extends TileSpec> list) {
            List<TileSpec> mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) list);
            mutableList.removeAll(this.tileSpecs);
            return mutableList;
        }

        public final Collection<TileSpec> component1() {
            return this.tileSpecs;
        }

        public final RemoveTiles copy(Collection<? extends TileSpec> collection) {
            return new RemoveTiles(collection);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof RemoveTiles) && Intrinsics.areEqual(this.tileSpecs, ((RemoveTiles) obj).tileSpecs);
        }

        public final Collection<TileSpec> getTileSpecs() {
            return this.tileSpecs;
        }

        public final int hashCode() {
            return this.tileSpecs.hashCode();
        }

        public String toString() {
            return "RemoveTiles(tileSpecs=" + this.tileSpecs + ")";
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public final class ResetToDefault implements ChangeAction {
        private final List<TileSpec> defaultTiles;

        /* JADX WARN: Multi-variable type inference failed */
        public ResetToDefault(List<? extends TileSpec> list) {
            this.defaultTiles = list;
        }

        @Override // com.android.systemui.qs.pipeline.data.repository.UserTileSpecRepository.ChangeAction
        public List<TileSpec> apply(List<? extends TileSpec> list) {
            return this.defaultTiles;
        }

        public final List<TileSpec> component1() {
            return this.defaultTiles;
        }

        public final ResetToDefault copy(List<? extends TileSpec> list) {
            return new ResetToDefault(list);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof ResetToDefault) && Intrinsics.areEqual(this.defaultTiles, ((ResetToDefault) obj).defaultTiles);
        }

        public final List<TileSpec> getDefaultTiles() {
            return this.defaultTiles;
        }

        public final int hashCode() {
            return this.defaultTiles.hashCode();
        }

        public String toString() {
            return MessageTemplateData$$ExternalSyntheticOutline0.m("ResetToDefault(defaultTiles=", this.defaultTiles, ")");
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class RestoreTiles implements ChangeAction {
        private final Set<TileSpec> currentAutoAdded;
        private final RestoreData restoreData;

        /* JADX WARN: Multi-variable type inference failed */
        public RestoreTiles(RestoreData restoreData, Set<? extends TileSpec> set) {
            this.restoreData = restoreData;
            this.currentAutoAdded = set;
        }

        @Override // com.android.systemui.qs.pipeline.data.repository.UserTileSpecRepository.ChangeAction
        public List<TileSpec> apply(List<? extends TileSpec> list) {
            return UserTileSpecRepository.Companion.reconcileTiles(list, this.currentAutoAdded, this.restoreData);
        }

        public final RestoreData component1() {
            return this.restoreData;
        }

        public final Set<TileSpec> component2() {
            return this.currentAutoAdded;
        }

        public final RestoreTiles copy(RestoreData restoreData, Set<? extends TileSpec> set) {
            return new RestoreTiles(restoreData, set);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof RestoreTiles)) {
                return false;
            }
            RestoreTiles restoreTiles = (RestoreTiles) obj;
            return Intrinsics.areEqual(this.restoreData, restoreTiles.restoreData) && Intrinsics.areEqual(this.currentAutoAdded, restoreTiles.currentAutoAdded);
        }

        public final Set<TileSpec> getCurrentAutoAdded() {
            return this.currentAutoAdded;
        }

        public final RestoreData getRestoreData() {
            return this.restoreData;
        }

        public final int hashCode() {
            return this.currentAutoAdded.hashCode() + (this.restoreData.hashCode() * 31);
        }

        public String toString() {
            return "RestoreTiles(restoreData=" + this.restoreData + ", currentAutoAdded=" + this.currentAutoAdded + ")";
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.qs.pipeline.data.repository.UserTileSpecRepository$loadTilesFromSettings$1, reason: invalid class name */
    final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return UserTileSpecRepository.this.loadTilesFromSettings(0, this);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.qs.pipeline.data.repository.UserTileSpecRepository$loadTilesFromSettings$2, reason: invalid class name */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        final /* synthetic */ int $userId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(int i, Continuation continuation) {
            super(2, continuation);
            this.$userId = i;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return UserTileSpecRepository.this.new AnonymousClass2(this.$userId, continuation);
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
            String stringForUser = UserTileSpecRepository.this.secureSettings.getStringForUser("sysui_qs_tiles", this.$userId);
            return stringForUser == null ? "" : stringForUser;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.qs.pipeline.data.repository.UserTileSpecRepository$loadTilesFromSettingsAndParse$1, reason: invalid class name and case insensitive filesystem */
    final class C14991 extends ContinuationImpl {
        int I$0;
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C14991(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return UserTileSpecRepository.this.loadTilesFromSettingsAndParse(0, this);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.qs.pipeline.data.repository.UserTileSpecRepository$resetToDefault$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes6.dex */
    final class C15001 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public C15001(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return UserTileSpecRepository.this.resetToDefault(this);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.qs.pipeline.data.repository.UserTileSpecRepository$tiles$1, reason: invalid class name and case insensitive filesystem */
    final class C15011 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C15011(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return UserTileSpecRepository.this.tiles(this);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.qs.pipeline.data.repository.UserTileSpecRepository$tiles$2, reason: invalid class name and case insensitive filesystem */
    final class C15022 extends SuspendLambda implements Function2 {
        Object L$0;
        int label;

        public C15022(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return UserTileSpecRepository.this.new C15022(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C15022) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            UserTileSpecRepository userTileSpecRepository;
            boolean z;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                z = true;
                if (i != 1) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                userTileSpecRepository = (UserTileSpecRepository) this.L$0;
                ResultKt.throwOnFailure(obj);
                if (!((Boolean) obj).booleanValue()) {
                }
                userTileSpecRepository.isHeadlessSystemUser = z;
                return Unit.INSTANCE;
            }
            ResultKt.throwOnFailure(obj);
            userTileSpecRepository = UserTileSpecRepository.this;
            z = false;
            userTileSpecRepository.isHeadlessSystemUser = z;
            return Unit.INSTANCE;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.qs.pipeline.data.repository.UserTileSpecRepository$tiles$3, reason: invalid class name */
    final class AnonymousClass3 extends SuspendLambda implements Function3 {
        int I$0;
        /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        Object L$2;
        Object L$3;
        int label;

        public AnonymousClass3(Continuation continuation) {
            super(3, continuation);
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            AnonymousClass3 anonymousClass3 = UserTileSpecRepository.this.new AnonymousClass3((Continuation) obj3);
            anonymousClass3.L$0 = (List) obj;
            anonymousClass3.L$1 = (ChangeAction) obj2;
            return anonymousClass3.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            List<TileSpec> listApply;
            List<TileSpec> list;
            List<? extends TileSpec> list2 = (List) this.L$0;
            ChangeAction changeAction = (ChangeAction) this.L$1;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                listApply = changeAction.apply(list2);
                UserTileSpecRepository userTileSpecRepository = UserTileSpecRepository.this;
                if (!Intrinsics.areEqual(list2, listApply)) {
                    if (changeAction instanceof RestoreTiles) {
                        userTileSpecRepository.logger.logTilesRestoredAndReconciled(list2, listApply, userTileSpecRepository.userId);
                    } else {
                        userTileSpecRepository.logger.logProcessTileChange(changeAction, listApply, userTileSpecRepository.userId);
                    }
                }
                if (changeAction instanceof RestoreTiles) {
                    Channel channel = userTileSpecRepository._tilesUpgradePath;
                    TilesUpgradePath.RestoreFromBackup restoreFromBackup = new TilesUpgradePath.RestoreFromBackup(TilesUpgradePath.RestoreFromBackup.m6516constructorimpl(CollectionsKt___CollectionsKt.toSet(listApply)));
                    this.L$0 = SpillingKt.nullOutSpilledVariable(list2);
                    this.L$1 = SpillingKt.nullOutSpilledVariable(changeAction);
                    this.L$2 = listApply;
                    this.L$3 = SpillingKt.nullOutSpilledVariable(listApply);
                    this.I$0 = 0;
                    this.label = 1;
                    if (channel.send(restoreFromBackup, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    list = listApply;
                }
                return CollectionsKt___CollectionsKt.distinct(listApply);
            }
            if (i != 1) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            list = (List) this.L$2;
            ResultKt.throwOnFailure(obj);
            listApply = list;
            return CollectionsKt___CollectionsKt.distinct(listApply);
        }
    }

    public UserTileSpecRepository(int i, DefaultTilesRepository defaultTilesRepository, SecureSettings secureSettings, IQsSettingInitialStateRepository iQsSettingInitialStateRepository, HeadlessSystemUserMode headlessSystemUserMode, QSPipelineLogger qSPipelineLogger, UserRepository userRepository, CoroutineScope coroutineScope, CoroutineDispatcher coroutineDispatcher) {
        this.userId = i;
        this.defaultTilesRepository = defaultTilesRepository;
        this.secureSettings = secureSettings;
        this.initialStateRepository = iQsSettingInitialStateRepository;
        this.hsum = headlessSystemUserMode;
        this.logger = qSPipelineLogger;
        this.userRepository = userRepository;
        this.applicationScope = coroutineScope;
        this.backgroundDispatcher = coroutineDispatcher;
        Channel channelChannel$default = ChannelKt.Channel$default(3, 6, null);
        this._tilesUpgradePath = channelChannel$default;
        this.tilesUpgradePath = channelChannel$default;
        this.changeEvents = SharedFlowKt.MutableSharedFlow$default(0, 10, null, 5);
    }

    public static final Object access$storeTiles(UserTileSpecRepository userTileSpecRepository, int i, List list, Continuation continuation) {
        userTileSpecRepository.getClass();
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (!(((TileSpec) obj) instanceof TileSpec.Invalid)) {
                arrayList.add(obj);
            }
        }
        Object objWithContext = BuildersKt.withContext(userTileSpecRepository.backgroundDispatcher, new UserTileSpecRepository$storeTiles$2(userTileSpecRepository, CollectionsKt___CollectionsKt.joinToString$default(arrayList, ",", null, null, new PropertyReference1Impl() { // from class: com.android.systemui.qs.pipeline.data.repository.UserTileSpecRepository$storeTiles$toStore$2
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public final Object get(Object obj2) {
                return ((TileSpec) obj2).getSpec();
            }
        }, 30), i, null), continuation);
        return objWithContext == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithContext : Unit.INSTANCE;
    }

    private final List<TileSpec> getDefaultTiles() {
        return this.defaultTilesRepository.getDefaultTiles(this.isHeadlessSystemUser);
    }

    public final Object addTile(TileSpec tileSpec, int i, Continuation continuation) {
        Object objEmit;
        return (!(tileSpec instanceof TileSpec.Invalid) && (objEmit = this.changeEvents.emit(new AddTile(tileSpec, i), continuation)) == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) ? objEmit : Unit.INSTANCE;
    }

    public final ReceiveChannel getTilesUpgradePath() {
        return this.tilesUpgradePath;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object loadTilesFromSettings(int r8, kotlin.coroutines.jvm.internal.ContinuationImpl r9) {
        /*
            r7 = this;
            boolean r0 = r9 instanceof com.android.systemui.qs.pipeline.data.repository.UserTileSpecRepository.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r9
            com.android.systemui.qs.pipeline.data.repository.UserTileSpecRepository$loadTilesFromSettings$1 r0 = (com.android.systemui.qs.pipeline.data.repository.UserTileSpecRepository.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.qs.pipeline.data.repository.UserTileSpecRepository$loadTilesFromSettings$1 r0 = new com.android.systemui.qs.pipeline.data.repository.UserTileSpecRepository$loadTilesFromSettings$1
            r0.<init>(r9)
        L18:
            java.lang.Object r9 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L36
            if (r2 != r4) goto L30
            int r8 = r0.I$0
            java.lang.Object r0 = r0.L$0
            com.android.systemui.qs.pipeline.data.repository.UserTileSpecRepository$Companion r0 = (com.android.systemui.qs.pipeline.data.repository.UserTileSpecRepository.Companion) r0
            kotlin.ResultKt.throwOnFailure(r9)
            goto L52
        L30:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r7)
            return r3
        L36:
            kotlin.ResultKt.throwOnFailure(r9)
            com.android.systemui.qs.pipeline.data.repository.UserTileSpecRepository$Companion r9 = com.android.systemui.qs.pipeline.data.repository.UserTileSpecRepository.Companion
            kotlinx.coroutines.CoroutineDispatcher r2 = r7.backgroundDispatcher
            com.android.systemui.qs.pipeline.data.repository.UserTileSpecRepository$loadTilesFromSettings$2 r5 = new com.android.systemui.qs.pipeline.data.repository.UserTileSpecRepository$loadTilesFromSettings$2
            r5.<init>(r8, r3)
            r0.L$0 = r9
            r0.I$0 = r8
            r0.label = r4
            java.lang.Object r0 = kotlinx.coroutines.BuildersKt.withContext(r2, r5, r0)
            if (r0 != r1) goto L4f
            return r1
        L4f:
            r6 = r0
            r0 = r9
            r9 = r6
        L52:
            java.lang.String r9 = (java.lang.String) r9
            r0.getClass()
            com.android.systemui.qs.pipeline.data.repository.TilesSettingConverter r0 = com.android.systemui.qs.pipeline.data.repository.TilesSettingConverter.INSTANCE
            java.util.List r9 = r0.toTilesList(r9)
            java.util.List r0 = com.android.systemui.qs.pipeline.shared.InternetTileMigration.migrateInternetTile(r9)
            boolean r9 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r9)
            if (r9 != 0) goto L6c
            com.android.systemui.qs.pipeline.shared.logging.QSPipelineLogger r7 = r7.logger
            r7.logInternetTileMigrationOnTileLoad(r8)
        L6c:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.qs.pipeline.data.repository.UserTileSpecRepository.loadTilesFromSettings(int, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x0078, code lost:
    
        if (r6.send(r3, r0) == r1) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x007b, code lost:
    
        r0 = r9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0089, code lost:
    
        if (r6.send(r2, r0) == r1) goto L29;
     */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00a6 A[LOOP:0: B:31:0x00a0->B:33:0x00a6, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object loadTilesFromSettingsAndParse(int r8, kotlin.coroutines.jvm.internal.ContinuationImpl r9) {
        /*
            r7 = this;
            boolean r0 = r9 instanceof com.android.systemui.qs.pipeline.data.repository.UserTileSpecRepository.C14991
            if (r0 == 0) goto L13
            r0 = r9
            com.android.systemui.qs.pipeline.data.repository.UserTileSpecRepository$loadTilesFromSettingsAndParse$1 r0 = (com.android.systemui.qs.pipeline.data.repository.UserTileSpecRepository.C14991) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.qs.pipeline.data.repository.UserTileSpecRepository$loadTilesFromSettingsAndParse$1 r0 = new com.android.systemui.qs.pipeline.data.repository.UserTileSpecRepository$loadTilesFromSettingsAndParse$1
            r0.<init>(r9)
        L18:
            java.lang.Object r9 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 3
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L43
            if (r2 == r5) goto L3d
            if (r2 == r4) goto L33
            if (r2 != r3) goto L2c
            goto L33
        L2c:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r7)
            r7 = 0
            return r7
        L33:
            int r8 = r0.I$0
            java.lang.Object r0 = r0.L$0
            java.util.List r0 = (java.util.List) r0
            kotlin.ResultKt.throwOnFailure(r9)
            goto L8c
        L3d:
            int r8 = r0.I$0
            kotlin.ResultKt.throwOnFailure(r9)
            goto L51
        L43:
            kotlin.ResultKt.throwOnFailure(r9)
            r0.I$0 = r8
            r0.label = r5
            java.lang.Object r9 = r7.loadTilesFromSettings(r8, r0)
            if (r9 != r1) goto L51
            goto L8b
        L51:
            java.util.List r9 = (java.util.List) r9
            r2 = r9
            java.util.Collection r2 = (java.util.Collection) r2
            boolean r2 = r2.isEmpty()
            kotlinx.coroutines.channels.Channel r6 = r7._tilesUpgradePath
            if (r2 != 0) goto L7d
            r2 = r9
            java.lang.Iterable r2 = (java.lang.Iterable) r2
            java.util.Set r2 = kotlin.collections.CollectionsKt___CollectionsKt.toSet(r2)
            java.util.Set r2 = com.android.systemui.qs.pipeline.shared.TilesUpgradePath.ReadFromSettings.m6514constructorimpl(r2)
            com.android.systemui.qs.pipeline.shared.TilesUpgradePath$ReadFromSettings r3 = new com.android.systemui.qs.pipeline.shared.TilesUpgradePath$ReadFromSettings
            r3.<init>(r2)
            r0.L$0 = r9
            r0.I$0 = r8
            r0.label = r4
            java.lang.Object r0 = r6.send(r3, r0)
            if (r0 != r1) goto L7b
            goto L8b
        L7b:
            r0 = r9
            goto L8c
        L7d:
            com.android.systemui.qs.pipeline.shared.TilesUpgradePath$DefaultSet r2 = com.android.systemui.qs.pipeline.shared.TilesUpgradePath.DefaultSet.INSTANCE
            r0.L$0 = r9
            r0.I$0 = r8
            r0.label = r3
            java.lang.Object r0 = r6.send(r2, r0)
            if (r0 != r1) goto L7b
        L8b:
            return r1
        L8c:
            com.android.systemui.qs.pipeline.data.repository.IQsSettingInitialStateRepository r9 = r7.initialStateRepository
            r1 = r0
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            java.util.ArrayList r2 = new java.util.ArrayList
            r3 = 10
            int r3 = kotlin.collections.CollectionsKt__IterablesKt.collectionSizeOrDefault(r1, r3)
            r2.<init>(r3)
            java.util.Iterator r1 = r1.iterator()
        La0:
            boolean r3 = r1.hasNext()
            if (r3 == 0) goto Lb4
            java.lang.Object r3 = r1.next()
            com.android.systemui.qs.pipeline.shared.TileSpec r3 = (com.android.systemui.qs.pipeline.shared.TileSpec) r3
            java.lang.String r3 = r3.getSpec()
            r2.add(r3)
            goto La0
        Lb4:
            r9.setInitTileSpecs(r8, r2)
            r9 = r0
            java.util.Collection r9 = (java.util.Collection) r9
            boolean r9 = r9.isEmpty()
            if (r9 != 0) goto Lc7
            com.android.systemui.qs.pipeline.shared.logging.QSPipelineLogger r7 = r7.logger
            r9 = 0
            r7.logParsedTiles(r0, r9, r8)
            return r0
        Lc7:
            java.util.List r9 = r7.getDefaultTiles()
            com.android.systemui.qs.pipeline.shared.logging.QSPipelineLogger r7 = r7.logger
            r7.logParsedTiles(r9, r5, r8)
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.qs.pipeline.data.repository.UserTileSpecRepository.loadTilesFromSettingsAndParse(int, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    public final Object onPackageRemoved(String str, Continuation continuation) {
        Object objEmit = this.changeEvents.emit(new PackageRemoved(str), continuation);
        return objEmit == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objEmit : Unit.INSTANCE;
    }

    public final Object prependDefault(Continuation continuation) {
        Object objEmit = this.changeEvents.emit(new PrependDefault(getDefaultTiles()), continuation);
        return objEmit == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objEmit : Unit.INSTANCE;
    }

    public final Object reconcileRestore(RestoreData restoreData, Set<? extends TileSpec> set, Continuation continuation) {
        Object objEmit = this.changeEvents.emit(new RestoreTiles(restoreData, set), continuation);
        return objEmit == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objEmit : Unit.INSTANCE;
    }

    public final Object removeTiles(Collection<? extends TileSpec> collection, Continuation continuation) {
        Object objEmit = this.changeEvents.emit(new RemoveTiles(collection), continuation);
        return objEmit == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objEmit : Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object resetToDefault(kotlin.coroutines.Continuation r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof com.android.systemui.qs.pipeline.data.repository.UserTileSpecRepository.C15001
            if (r0 == 0) goto L13
            r0 = r6
            com.android.systemui.qs.pipeline.data.repository.UserTileSpecRepository$resetToDefault$1 r0 = (com.android.systemui.qs.pipeline.data.repository.UserTileSpecRepository.C15001) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.qs.pipeline.data.repository.UserTileSpecRepository$resetToDefault$1 r0 = new com.android.systemui.qs.pipeline.data.repository.UserTileSpecRepository$resetToDefault$1
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L30
            if (r2 != r3) goto L29
            kotlin.ResultKt.throwOnFailure(r6)
            goto L47
        L29:
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r5)
            r5 = 0
            return r5
        L30:
            kotlin.ResultKt.throwOnFailure(r6)
            kotlinx.coroutines.flow.MutableSharedFlow r6 = r5.changeEvents
            com.android.systemui.qs.pipeline.data.repository.UserTileSpecRepository$ResetToDefault r2 = new com.android.systemui.qs.pipeline.data.repository.UserTileSpecRepository$ResetToDefault
            java.util.List r4 = r5.getDefaultTiles()
            r2.<init>(r4)
            r0.label = r3
            java.lang.Object r6 = r6.emit(r2, r0)
            if (r6 != r1) goto L47
            return r1
        L47:
            java.util.List r5 = r5.getDefaultTiles()
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.qs.pipeline.data.repository.UserTileSpecRepository.resetToDefault(kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final Object setTiles(List<? extends TileSpec> list, Continuation continuation) {
        Object objEmit = this.changeEvents.emit(new ChangeTiles(list), continuation);
        return objEmit == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objEmit : Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00a9 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00aa A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object tiles(kotlin.coroutines.Continuation r14) {
        /*
            r13 = this;
            boolean r0 = r14 instanceof com.android.systemui.qs.pipeline.data.repository.UserTileSpecRepository.C15011
            if (r0 == 0) goto L13
            r0 = r14
            com.android.systemui.qs.pipeline.data.repository.UserTileSpecRepository$tiles$1 r0 = (com.android.systemui.qs.pipeline.data.repository.UserTileSpecRepository.C15011) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.qs.pipeline.data.repository.UserTileSpecRepository$tiles$1 r0 = new com.android.systemui.qs.pipeline.data.repository.UserTileSpecRepository$tiles$1
            r0.<init>(r14)
        L18:
            java.lang.Object r14 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 3
            r4 = 2
            r5 = 1
            r6 = 0
            if (r2 == 0) goto L4a
            if (r2 == r5) goto L46
            if (r2 == r4) goto L3a
            if (r2 != r3) goto L34
            java.lang.Object r0 = r0.L$0
            com.android.systemui.qs.pipeline.data.repository.UserTileSpecRepository r0 = (com.android.systemui.qs.pipeline.data.repository.UserTileSpecRepository) r0
            kotlin.ResultKt.throwOnFailure(r14)
            goto L92
        L34:
            java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r13)
            return r6
        L3a:
            java.lang.Object r2 = r0.L$1
            kotlinx.coroutines.flow.Flow r2 = (kotlinx.coroutines.flow.Flow) r2
            java.lang.Object r4 = r0.L$0
            com.android.systemui.qs.pipeline.data.repository.UserTileSpecRepository r4 = (com.android.systemui.qs.pipeline.data.repository.UserTileSpecRepository) r4
            kotlin.ResultKt.throwOnFailure(r14)
            goto L73
        L46:
            kotlin.ResultKt.throwOnFailure(r14)
            goto L61
        L4a:
            kotlin.ResultKt.throwOnFailure(r14)
            kotlinx.coroutines.flow.StateFlow r14 = r13._tiles
            if (r14 != 0) goto La5
            kotlinx.coroutines.CoroutineDispatcher r14 = r13.backgroundDispatcher
            com.android.systemui.qs.pipeline.data.repository.UserTileSpecRepository$tiles$2 r2 = new com.android.systemui.qs.pipeline.data.repository.UserTileSpecRepository$tiles$2
            r2.<init>(r6)
            r0.label = r5
            java.lang.Object r14 = kotlinx.coroutines.BuildersKt.withContext(r14, r2, r0)
            if (r14 != r1) goto L61
            goto L90
        L61:
            kotlinx.coroutines.flow.MutableSharedFlow r2 = r13.changeEvents
            r0.L$0 = r13
            r0.L$1 = r2
            r0.label = r4
            int r14 = r13.userId
            java.lang.Object r14 = r13.loadTilesFromSettingsAndParse(r14, r0)
            if (r14 != r1) goto L72
            goto L90
        L72:
            r4 = r13
        L73:
            com.android.systemui.qs.pipeline.data.repository.UserTileSpecRepository$tiles$3 r5 = new com.android.systemui.qs.pipeline.data.repository.UserTileSpecRepository$tiles$3
            r5.<init>(r6)
            kotlinx.coroutines.flow.Flow r14 = kotlinx.coroutines.flow.FlowKt.scan(r2, r14, r5)
            kotlinx.coroutines.CoroutineDispatcher r2 = r13.backgroundDispatcher
            kotlinx.coroutines.flow.Flow r14 = kotlinx.coroutines.flow.FlowKt.flowOn(r14, r2)
            kotlinx.coroutines.CoroutineScope r2 = r13.applicationScope
            r0.L$0 = r4
            r0.L$1 = r6
            r0.label = r3
            java.lang.Object r14 = kotlinx.coroutines.flow.FlowKt.stateIn(r14, r2, r0)
            if (r14 != r1) goto L91
        L90:
            return r1
        L91:
            r0 = r4
        L92:
            kotlinx.coroutines.flow.StateFlow r14 = (kotlinx.coroutines.flow.StateFlow) r14
            kotlinx.coroutines.CoroutineScope r7 = r13.applicationScope
            kotlinx.coroutines.CoroutineDispatcher r9 = r13.backgroundDispatcher
            com.android.systemui.qs.pipeline.data.repository.UserTileSpecRepository$startFlowCollections$1 r11 = new com.android.systemui.qs.pipeline.data.repository.UserTileSpecRepository$startFlowCollections$1
            r11.<init>(r13, r6, r14)
            r12 = 5
            r8 = 0
            r10 = 0
            com.android.app.tracing.coroutines.CoroutineTracingKt.launchTraced$default(r7, r8, r9, r10, r11, r12)
            r0._tiles = r14
        La5:
            kotlinx.coroutines.flow.StateFlow r13 = r13._tiles
            if (r13 != 0) goto Laa
            return r6
        Laa:
            return r13
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.qs.pipeline.data.repository.UserTileSpecRepository.tiles(kotlin.coroutines.Continuation):java.lang.Object");
    }
}
