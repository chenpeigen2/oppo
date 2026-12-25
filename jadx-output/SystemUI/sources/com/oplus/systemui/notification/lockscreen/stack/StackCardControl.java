package com.oplus.systemui.notification.lockscreen.stack;

import android.content.Context;
import android.util.Log;
import android.util.PluralsMessageFormatter;
import androidx.collection.FloatList$$ExternalSyntheticOutline0;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.collection.MutableVectorKt$$ExternalSyntheticOutline0;
import androidx.compose.runtime.snapshots.SnapshotStateMap;
import com.android.systemui.R;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.media.controls.shared.model.MediaData;
import com.android.systemui.media.controls.ui.controller.MediaPlayerData;
import com.android.systemui.plugins.custom.CustomRowEntry;
import com.android.systemui.statusbar.OplusLockscreenShadeTransitionControllerEx;
import com.android.systemui.statusbar.notification.row.ExpandableNotificationRow;
import com.android.systemui.statusbar.notification.row.ExpandableView;
import com.android.systemui.statusbar.notification.row.OplusExpandableViewProxy;
import com.android.systemui.statusbar.notification.row.RowInflaterTask$$ExternalSyntheticOutline0;
import com.android.systemui.statusbar.notification.stack.MediaContainerView;
import com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayout;
import com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayoutController;
import com.android.systemui.statusbar.notification.stack.OplusExpandableViewStateEx;
import com.android.systemui.statusbar.notification.stack.SectionHeaderView;
import com.oplus.systemui.notification.lockscreen.ILockScreenExtStateController;
import com.oplus.systemui.notification.lockscreen.capsule.CapsuleCardControl;
import com.oplus.systemui.notification.lockscreen.effect.ExtStateAnimParams;
import com.oplus.systemui.notification.lockscreen.immersive.ImmersiveCardControl;
import com.oplus.systemui.notification.lockscreen.stack.algorithm.StackAlgorithmManager;
import com.oplus.systemui.notification.lockscreen.stack.algorithm.StaticStackAlgorithm;
import com.oplus.systemui.notification.lockscreen.stack.updater.CapsuleUpdater;
import com.oplus.systemui.notification.lockscreen.stack.updater.ImmersiveUpdater;
import com.oplus.systemui.notification.lockscreen.stack.updater.SinkingStackUpdater;
import com.oplus.systemui.notification.lockscreen.stack.updater.TopStackUpdater;
import com.oplus.systemui.notification.lockscreen.statemanager.FocusCard;
import com.oplus.systemui.notification.lockscreen.statemanager.ICardControl;
import com.oplus.systemui.notification.lockscreen.statemanager.ICardControlKt;
import com.oplus.systemui.notification.lockscreen.statemanager.LockScreenNotificationRectManager;
import com.oplus.systemui.notification.lockscreen.statemanager.NotificationDisplayRectCallbackWrapper;
import com.oplus.systemui.notification.lockscreen.statemanager.SeedlingFocusCard;
import com.oplus.systemui.notification.row.overlay.OplusNotificationOverlayInteractor;
import com.oplus.systemui.separate.OplusSeparateNotificationAndQSState;
import com.oplus.systemui.statusbar.notification.customcard.OplusCustomRow;
import com.oplus.systemui.statusbar.notification.stack.NotificationStackScrollLayoutExtImpl;
import com.oplusos.systemui.common.util.LogUtil;
import dagger.Lazy;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class StackCardControl implements ICardControl {
    private static final String EMPTY_SUMMARY_INFO = "";
    private static final String NOTIFICATION_COUNT_KEY = "count";
    private static final String TAG = "StackCardControl";
    private final Lazy ambientState;
    private final Lazy biometricAuthController;
    private final Lazy capsuleCardControl;
    private final Lazy capsuleContainer;
    private final IStackViewUpdater capsuleUpdater;
    private final Context context;
    private final Lazy extNssl;
    private final Lazy immersiveCardControl;
    private final IStackViewUpdater immersiveUpdater;
    public boolean isExtStateAnimFirstFrame;
    private final Lazy lockScreenExtStateController;
    private final Lazy lockScreenNotificationRectManager;
    private final LogBuffer logBuffer;
    private final Lazy npvc;
    private final Lazy nsslController;
    private final OplusNotificationOverlayInteractor overlayInteractor;
    private final Runnable pointRunnable;
    private final OplusSeparateNotificationAndQSState separateNotificationAndQSState;
    private final OplusLockscreenShadeTransitionControllerEx shadeTransitionControllerEx;
    private final IStackViewUpdater sinkingStackUpdater;
    private final StackAlgorithmManager stackAlgorithmManager;
    private final Lazy statusBarKeyguardViewManagerLazy;
    private final TopStackUpdater topStackUpdater;
    public static final Companion Companion = new Companion();
    private static final List<String> APP_NAME_KEYS = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"APP1", "APP2", "APP3", "APP4"});
    private static final List<Integer> SUMMARY_INFO_STRING_RES = CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf(R.string.notification_stacked_summary_info_1_app_name), Integer.valueOf(R.string.notification_stacked_summary_info_2_app_name), Integer.valueOf(R.string.notification_stacked_summary_info_3_app_name), Integer.valueOf(R.string.notification_stacked_summary_info_4_app_name), Integer.valueOf(R.string.notification_stacked_summary_info_more_than_4_app_name)});

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        /* JADX WARN: Removed duplicated region for block: B:7:0x0021  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public static int getNotificationCount(java.util.List r5) {
            /*
                java.util.ArrayList r0 = new java.util.ArrayList
                r1 = 10
                int r1 = kotlin.collections.CollectionsKt__IterablesKt.collectionSizeOrDefault(r5, r1)
                r0.<init>(r1)
                java.util.Iterator r5 = r5.iterator()
            Lf:
                boolean r1 = r5.hasNext()
                r2 = 0
                if (r1 == 0) goto L45
                java.lang.Object r1 = r5.next()
                com.android.systemui.statusbar.notification.row.ExpandableView r1 = (com.android.systemui.statusbar.notification.row.ExpandableView) r1
                boolean r3 = r1 instanceof com.oplus.systemui.statusbar.notification.customcard.OplusCustomRow
                r4 = 1
                if (r3 == 0) goto L23
            L21:
                r2 = r4
                goto L3d
            L23:
                boolean r3 = r1 instanceof com.android.systemui.statusbar.notification.row.ExpandableNotificationRow
                if (r3 == 0) goto L38
                com.android.systemui.statusbar.notification.row.ExpandableNotificationRow r1 = (com.android.systemui.statusbar.notification.row.ExpandableNotificationRow) r1
                com.android.systemui.statusbar.notification.stack.NotificationChildrenContainer r2 = r1.getChildrenContainer()
                boolean r1 = r1.mIsSummaryWithChildren
                if (r1 == 0) goto L21
                if (r2 == 0) goto L21
                int r2 = r2.getUntruncatedChildCount()
                goto L3d
            L38:
                boolean r1 = r1 instanceof com.android.systemui.statusbar.notification.stack.MediaContainerView
                if (r1 == 0) goto L3d
                goto L21
            L3d:
                java.lang.Integer r1 = java.lang.Integer.valueOf(r2)
                r0.add(r1)
                goto Lf
            L45:
                java.util.Iterator r5 = r0.iterator()
                boolean r0 = r5.hasNext()
                if (r0 == 0) goto L76
                java.lang.Object r0 = r5.next()
            L53:
                boolean r1 = r5.hasNext()
                if (r1 == 0) goto L6f
                java.lang.Object r1 = r5.next()
                java.lang.Number r1 = (java.lang.Number) r1
                int r1 = r1.intValue()
                java.lang.Number r0 = (java.lang.Number) r0
                int r0 = r0.intValue()
                int r0 = r0 + r1
                java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
                goto L53
            L6f:
                java.lang.Number r0 = (java.lang.Number) r0
                int r5 = r0.intValue()
                return r5
            L76:
                java.lang.String r5 = "Empty collection can't be reduced."
                com.coe.expr.Expressions$28$$ExternalSyntheticBUOutline0.m(r5)
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.notification.lockscreen.stack.StackCardControl.Companion.getNotificationCount(java.util.List):int");
        }

        public final float getStackViewScaleInCapsuleState(ExpandableView expandableView, int i) {
            float fFloatValue;
            OplusExpandableViewProxy proxy = expandableView.mExpandableViewEx.getProxy();
            if ((proxy != null ? proxy.getProxyView() : null) != null) {
                fFloatValue = 1.0f;
            } else if (i == 1) {
                fFloatValue = ExtStateAnimParams.StackToCapsule.INSTANCE.getFIREST_ITEM_SCALE().get().floatValue();
            } else {
                ExtStateAnimParams.StackToCapsule stackToCapsule = ExtStateAnimParams.StackToCapsule.INSTANCE;
                fFloatValue = stackToCapsule.getFIREST_ITEM_SCALE().get().floatValue() - (stackToCapsule.getITEM_SCALE_DIFF().get().floatValue() * (i - 1));
            }
            float fFloatValue2 = ExtStateAnimParams.StackToCapsule.INSTANCE.getITEM_SCALE_MINI().get().floatValue();
            return fFloatValue < fFloatValue2 ? fFloatValue2 : fFloatValue;
        }

        public final SummaryInfo updateKgNotificationSummaryInfo(List<? extends ExpandableView> list) {
            Object objM10817constructorimpl;
            MediaPlayerData.MediaSortKey mediaSortKey;
            MediaData data;
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                ExpandableView expandableView = (ExpandableView) next;
                if ((expandableView instanceof ExpandableNotificationRow) || (expandableView instanceof OplusCustomRow) || (expandableView instanceof MediaContainerView)) {
                    OplusExpandableViewStateEx oplusExpandableViewStateEx = expandableView.getViewState().mExpandableViewStateEx;
                    if (Intrinsics.areEqual(oplusExpandableViewStateEx != null ? Float.valueOf(oplusExpandableViewStateEx.getNotificationStackedProgress()) : null, 1.0f)) {
                        arrayList.add(next);
                    }
                }
            }
            if (arrayList.size() >= 2 && !arrayList.isEmpty()) {
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ExpandableView expandableView2 = (ExpandableView) obj;
                    if ((expandableView2 instanceof ExpandableNotificationRow) || (expandableView2 instanceof MediaContainerView)) {
                        String str = "";
                        if (!arrayList.isEmpty()) {
                            ArrayList arrayList2 = new ArrayList();
                            int size2 = arrayList.size();
                            int i2 = 0;
                            while (i2 < size2) {
                                Object obj2 = arrayList.get(i2);
                                i2++;
                                ExpandableView expandableView3 = (ExpandableView) obj2;
                                String string = expandableView3 instanceof OplusCustomRow ? ((OplusCustomRow) expandableView3).getResources().getString(R.string.notification_stacked_summary_info_custom_row_name) : expandableView3 instanceof ExpandableNotificationRow ? ((ExpandableNotificationRow) expandableView3).getAppName() : (!(expandableView3 instanceof MediaContainerView) || (mediaSortKey = (MediaPlayerData.MediaSortKey) CollectionsKt___CollectionsKt.firstOrNull(MediaPlayerData.INSTANCE.visiblePlayerKeys())) == null || (data = mediaSortKey.getData()) == null) ? null : data.getApp();
                                if (string != null) {
                                    arrayList2.add(string);
                                }
                            }
                            List listDistinct = CollectionsKt___CollectionsKt.distinct(arrayList2);
                            List list2 = StackCardControl.SUMMARY_INFO_STRING_RES;
                            int lastIndex = CollectionsKt__CollectionsKt.getLastIndex(listDistinct);
                            int lastIndex2 = CollectionsKt__CollectionsKt.getLastIndex(StackCardControl.SUMMARY_INFO_STRING_RES);
                            if (lastIndex > lastIndex2) {
                                lastIndex = lastIndex2;
                            }
                            Integer num = (Integer) CollectionsKt___CollectionsKt.getOrNull(list2, lastIndex);
                            if (num != null) {
                                int iIntValue = num.intValue();
                                try {
                                    SnapshotStateMap mutableStateMap = SnapshotStateKt.toMutableStateMap(CollectionsKt___CollectionsKt.zip(StackCardControl.APP_NAME_KEYS, listDistinct));
                                    StackCardControl.Companion.getClass();
                                    mutableStateMap.put(StackCardControl.NOTIFICATION_COUNT_KEY, Integer.valueOf(getNotificationCount(arrayList)));
                                    objM10817constructorimpl = Result.m10817constructorimpl(PluralsMessageFormatter.format(((ExpandableView) arrayList.get(0)).getResources(), mutableStateMap, iIntValue));
                                } catch (Throwable th) {
                                    objM10817constructorimpl = Result.m10817constructorimpl(ResultKt.createFailure(th));
                                }
                                Throwable thM10818exceptionOrNullimpl = Result.m10818exceptionOrNullimpl(objM10817constructorimpl);
                                if (thM10818exceptionOrNullimpl != null) {
                                    LogUtil.e$default(LogUtil.TAG_NOTIFICATION, StackCardControl.TAG, RowInflaterTask$$ExternalSyntheticOutline0.m("getStackedSummeryInfo : ", thM10818exceptionOrNullimpl), null, 8);
                                }
                                String str2 = (String) (objM10817constructorimpl instanceof Result.Failure ? null : objM10817constructorimpl);
                                if (str2 != null) {
                                    str = str2;
                                }
                            }
                        }
                        return new SummaryInfo((ExpandableView) CollectionsKt___CollectionsKt.firstOrNull((List) arrayList), str);
                    }
                }
            }
            return null;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class StackType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ StackType[] $VALUES;
        public static final StackType DYNAMIC_STACK;
        public static final StackType NOT_STACK;
        public static final StackType STATIC_STACK;

        static {
            StackType stackType = new StackType("STATIC_STACK", 0);
            STATIC_STACK = stackType;
            StackType stackType2 = new StackType("DYNAMIC_STACK", 1);
            DYNAMIC_STACK = stackType2;
            StackType stackType3 = new StackType("NOT_STACK", 2);
            NOT_STACK = stackType3;
            StackType[] stackTypeArr = {stackType, stackType2, stackType3};
            $VALUES = stackTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(stackTypeArr);
        }

        public static EnumEntries getEntries() {
            return $ENTRIES;
        }

        public static StackType valueOf(String str) {
            return (StackType) Enum.valueOf(StackType.class, str);
        }

        public static StackType[] values() {
            return (StackType[]) $VALUES.clone();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes8.dex */
    public final class SummaryInfo {
        private final ExpandableView expandableView;
        private final CharSequence info;

        public SummaryInfo(ExpandableView expandableView, CharSequence charSequence) {
            this.expandableView = expandableView;
            this.info = charSequence;
        }

        public final ExpandableView component1() {
            return this.expandableView;
        }

        public final CharSequence component2() {
            return this.info;
        }

        public final SummaryInfo copy(ExpandableView expandableView, CharSequence charSequence) {
            return new SummaryInfo(expandableView, charSequence);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof SummaryInfo)) {
                return false;
            }
            SummaryInfo summaryInfo = (SummaryInfo) obj;
            return Intrinsics.areEqual(this.expandableView, summaryInfo.expandableView) && Intrinsics.areEqual(this.info, summaryInfo.info);
        }

        public final ExpandableView getExpandableView() {
            return this.expandableView;
        }

        public final CharSequence getInfo() {
            return this.info;
        }

        public final int hashCode() {
            ExpandableView expandableView = this.expandableView;
            return this.info.hashCode() + ((expandableView == null ? 0 : expandableView.hashCode()) * 31);
        }

        public String toString() {
            return "SummaryInfo(expandableView=" + this.expandableView + ", info=" + ((Object) this.info) + ")";
        }
    }

    public StackCardControl(Context context, Lazy lazy, Lazy lazy2, Lazy lazy3, Lazy lazy4, Lazy lazy5, Lazy lazy6, OplusNotificationOverlayInteractor oplusNotificationOverlayInteractor, OplusSeparateNotificationAndQSState oplusSeparateNotificationAndQSState, Lazy lazy7, Lazy lazy8, OplusLockscreenShadeTransitionControllerEx oplusLockscreenShadeTransitionControllerEx, Lazy lazy9, LogBuffer logBuffer, StackAlgorithmManager stackAlgorithmManager, Lazy lazy10, Lazy lazy11) {
        this.context = context;
        this.npvc = lazy;
        this.nsslController = lazy2;
        this.capsuleCardControl = lazy3;
        this.immersiveCardControl = lazy4;
        this.extNssl = lazy5;
        this.lockScreenExtStateController = lazy6;
        this.overlayInteractor = oplusNotificationOverlayInteractor;
        this.separateNotificationAndQSState = oplusSeparateNotificationAndQSState;
        this.statusBarKeyguardViewManagerLazy = lazy7;
        this.ambientState = lazy8;
        this.shadeTransitionControllerEx = oplusLockscreenShadeTransitionControllerEx;
        this.capsuleContainer = lazy9;
        this.logBuffer = logBuffer;
        this.stackAlgorithmManager = stackAlgorithmManager;
        this.lockScreenNotificationRectManager = lazy10;
        this.biometricAuthController = lazy11;
        this.topStackUpdater = new TopStackUpdater(oplusLockscreenShadeTransitionControllerEx, oplusNotificationOverlayInteractor, stackAlgorithmManager, lazy5, logBuffer);
        this.sinkingStackUpdater = new SinkingStackUpdater(context, lazy, lazy8, oplusLockscreenShadeTransitionControllerEx, oplusNotificationOverlayInteractor, oplusSeparateNotificationAndQSState, stackAlgorithmManager, lazy5, (LockScreenNotificationRectManager) lazy10.get(), logBuffer);
        this.immersiveUpdater = new ImmersiveUpdater(lazy3, oplusSeparateNotificationAndQSState, lazy7, lazy6);
        this.capsuleUpdater = new CapsuleUpdater(lazy3, lazy9);
        StackCardControl$pointRunnable$1 stackCardControl$pointRunnable$1 = new StackCardControl$pointRunnable$1(0);
        stackCardControl$pointRunnable$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.pointRunnable = stackCardControl$pointRunnable$1;
    }

    public static Pair finishDisplayRect(float f, float f2) {
        return (Math.abs(f) > Float.MAX_VALUE || Math.abs(f2) > Float.MAX_VALUE || f2 < f) ? NotificationDisplayRectCallbackWrapper.Companion.getINVALID_DISPLAY_RECT_PAIR() : new Pair(Float.valueOf(f), Float.valueOf(f2));
    }

    private final FocusCard getFocusCard() {
        return ((ImmersiveCardControl) this.immersiveCardControl.get()).getFocusCard();
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0047  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static kotlin.Pair visualBoundsOrNull(com.android.systemui.statusbar.notification.row.ExpandableView r6) {
        /*
            com.android.systemui.statusbar.notification.stack.ExpandableViewState r0 = r6.getViewState()
            boolean r1 = r0.hidden
            r2 = 0
            if (r1 != 0) goto L69
            boolean r1 = r0.gone
            if (r1 != 0) goto L69
            boolean r6 = r6 instanceof com.android.systemui.statusbar.notification.emptyshade.ui.view.EmptyShadeView
            if (r6 == 0) goto L12
            goto L69
        L12:
            int r6 = r0.height
            int r1 = r0.clipBottomAmount
            int r6 = r6 - r1
            if (r6 >= 0) goto L1a
            r6 = 0
        L1a:
            float r6 = (float) r6
            r1 = 0
            int r3 = (r6 > r1 ? 1 : (r6 == r1 ? 0 : -1))
            if (r3 > 0) goto L21
            goto L69
        L21:
            com.android.systemui.statusbar.notification.stack.OplusExpandableViewStateEx r3 = r0.mExpandableViewStateEx
            r4 = 1065353216(0x3f800000, float:1.0)
            if (r3 == 0) goto L47
            com.android.systemui.statusbar.notification.animation.RowAnimationStateEx r3 = r3.getRowAnimationStateEx()
            if (r3 == 0) goto L47
            com.android.systemui.statusbar.notification.animation.ScaleState r3 = com.android.systemui.statusbar.notification.animation.RowAnimationStateEx.getRowScale$default(r3)
            if (r3 == 0) goto L47
            float r3 = r3.getScaleY()
            java.lang.Float r5 = java.lang.Float.valueOf(r3)
            int r1 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r1 <= 0) goto L40
            r2 = r5
        L40:
            if (r2 == 0) goto L47
            float r1 = r2.floatValue()
            goto L48
        L47:
            r1 = r4
        L48:
            float r2 = r0.getYTranslation()
            float r3 = r4 - r1
            float r3 = r3 * r6
            r5 = 1073741824(0x40000000, float:2.0)
            float r3 = r3 / r5
            float r3 = r3 + r2
            float r0 = r0.getYTranslation()
            float r1 = r1 + r4
            float r1 = r1 * r6
            float r1 = r1 / r5
            float r1 = r1 + r0
            kotlin.Pair r6 = new kotlin.Pair
            java.lang.Float r0 = java.lang.Float.valueOf(r3)
            java.lang.Float r1 = java.lang.Float.valueOf(r1)
            r6.<init>(r0, r1)
            return r6
        L69:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.notification.lockscreen.stack.StackCardControl.visualBoundsOrNull(com.android.systemui.statusbar.notification.row.ExpandableView):kotlin.Pair");
    }

    @Override // com.oplus.systemui.notification.lockscreen.statemanager.ICardControl
    public ExpandableView findSeedingView(String str) {
        Object obj;
        boolean zAreEqual;
        Iterator<T> it = ((NotificationStackScrollLayoutController) this.nsslController.get()).getView().getVisibleChildren().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            ExpandableView expandableView = (ExpandableView) next;
            if (expandableView instanceof OplusCustomRow) {
                CustomRowEntry entry = ((OplusCustomRow) expandableView).getEntry();
                zAreEqual = Intrinsics.areEqual(entry != null ? entry.getServiceId() : null, str);
            } else {
                zAreEqual = false;
            }
            if (zAreEqual) {
                obj = next;
                break;
            }
        }
        return (ExpandableView) obj;
    }

    public final StackType getCardStackType() {
        int newState = ((ILockScreenExtStateController.ExtStateEvent) ((ILockScreenExtStateController) this.lockScreenExtStateController.get()).getExtStateEvent().getValue()).getNewState();
        ILockScreenExtStateController.Companion.getClass();
        return newState == 0 ? this.topStackUpdater.getStackType() : newState == 3 ? this.sinkingStackUpdater.getStackType() : StackType.NOT_STACK;
    }

    public final ExpandableView getFirstCardForCapsule() {
        Object obj;
        Object next;
        Iterator<T> it = ((NotificationStackScrollLayoutController) this.nsslController.get()).getView().getVisibleChildren().iterator();
        while (true) {
            obj = null;
            if (!it.hasNext()) {
                break;
            }
            next = it.next();
            ExpandableView expandableView = (ExpandableView) next;
            if (!(expandableView instanceof SectionHeaderView)) {
                FocusCard focusCard = getFocusCard();
                SeedlingFocusCard seedlingFocusCard = focusCard instanceof SeedlingFocusCard ? (SeedlingFocusCard) focusCard : null;
                if (seedlingFocusCard == null || !(expandableView instanceof OplusCustomRow) || !Intrinsics.areEqual(((OplusCustomRow) expandableView).getEntry(), seedlingFocusCard.getData())) {
                    break;
                }
            }
        }
        obj = next;
        return (ExpandableView) obj;
    }

    public final int getFirstStackedVisibleHeight() {
        return (int) StaticStackAlgorithm.Companion.getFirstStackedNotificationVisibleHeight();
    }

    public final int getGapBetweenSeedlingCardAndFingerprint() {
        return (int) StaticStackAlgorithm.Companion.getGapBetweenSeedlingCardAndFingerprint();
    }

    public final boolean getHasNotificationStacked() {
        int newState = ((ILockScreenExtStateController.ExtStateEvent) ((ILockScreenExtStateController) this.lockScreenExtStateController.get()).getExtStateEvent().getValue()).getNewState();
        ILockScreenExtStateController.Companion.getClass();
        if (newState == 0) {
            return this.topStackUpdater.getHasNotificationStacked();
        }
        if (newState == 3) {
            return this.sinkingStackUpdater.getHasNotificationStacked();
        }
        if (newState == 1) {
            return this.capsuleUpdater.getHasNotificationStacked();
        }
        if (newState == 2) {
            return this.immersiveUpdater.getHasNotificationStacked();
        }
        return false;
    }

    public final int getPaddingBetweenElements() {
        return (int) StaticStackAlgorithm.Companion.getPaddingBetweenElements();
    }

    public final int getSecondStackedVisibleHeight() {
        return (int) StaticStackAlgorithm.Companion.getSecondStackedNotificationVisibleHeight();
    }

    @Override // com.oplus.systemui.notification.lockscreen.statemanager.ICardControl
    public int getViewTypeFlag() {
        return 1;
    }

    @Override // com.oplus.systemui.notification.lockscreen.statemanager.ICardControl
    public void hide(int i, int i2, boolean z, String str) {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
            StringBuilder sbM = FloatList$$ExternalSyntheticOutline0.m("[hide] ", i, i2, " -> ", " animate:");
            sbM.append(z);
            sbM.append(" from:");
            sbM.append(str);
            Log.d("SystemUi--Notification", "StackCardControl-->".concat(sbM.toString()));
        }
        ((CapsuleCardControl) this.capsuleCardControl.get()).requestUpdateChild("stackHideTo");
        if (!z) {
            ((NotificationStackScrollLayoutController) this.nsslController.get()).getView().requestChildrenUpdate$1();
            return;
        }
        Pair pair = TuplesKt.to(Integer.valueOf(i), Integer.valueOf(i2));
        int i3 = 19;
        if (!Intrinsics.areEqual(pair, TuplesKt.to(0, 1)) && Intrinsics.areEqual(pair, TuplesKt.to(3, 1))) {
            i3 = 21;
        }
        ((NotificationStackScrollLayoutExtImpl) this.extNssl.get()).requestAnimateKgNotificationStateTransform(i3, ICardControlKt.getFilter());
    }

    public final boolean isSinkingStaticStackState() {
        ILockScreenExtStateController.Companion companion = ILockScreenExtStateController.Companion;
        int newState = ((ILockScreenExtStateController.ExtStateEvent) ((ILockScreenExtStateController) this.lockScreenExtStateController.get()).getExtStateEvent().getValue()).getNewState();
        companion.getClass();
        return newState == 3 && getCardStackType() == StackType.STATIC_STACK;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x005a  */
    @Override // com.oplus.systemui.notification.lockscreen.statemanager.ICardControl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void show(int r6, int r7, boolean r8, java.lang.String r9) {
        /*
            r5 = this;
            com.oplus.systemui.notification.lockscreen.capsule.modle.datahandler.CapsuleDataPinHandler r0 = com.oplus.systemui.notification.lockscreen.capsule.modle.datahandler.CapsuleDataPinHandler.INSTANCE
            java.lang.String r1 = "ShowStackList"
            r0.cancelAllTimer(r1)
            r2 = 0
            r0.startNotifAggregate(r2, r1)
            boolean r0 = com.oplusos.systemui.common.util.LogUtil.getNormalDebug()
            java.lang.String r1 = "Notification"
            if (r0 == 0) goto L3d
            boolean r0 = com.oplusos.systemui.common.util.LogUtil.isTagValid(r1)
            if (r0 == 0) goto L3d
            java.lang.String r0 = "->"
            java.lang.String r3 = " animate:"
            java.lang.String r4 = "[show] "
            java.lang.StringBuilder r0 = androidx.collection.FloatList$$ExternalSyntheticOutline0.m(r4, r6, r7, r0, r3)
            r0.append(r8)
            java.lang.String r3 = " from:"
            r0.append(r3)
            r0.append(r9)
            java.lang.String r9 = r0.toString()
            java.lang.String r0 = "StackCardControl-->"
            java.lang.String r9 = r0.concat(r9)
            java.lang.String r0 = "SystemUi--Notification"
            android.util.Log.d(r0, r9)
        L3d:
            dagger.Lazy r9 = r5.capsuleCardControl
            java.lang.Object r9 = r9.get()
            com.oplus.systemui.notification.lockscreen.capsule.CapsuleCardControl r9 = (com.oplus.systemui.notification.lockscreen.capsule.CapsuleCardControl) r9
            boolean r9 = r9.getEventChangeToAnimation()
            r0 = 1
            r3 = 3
            if (r9 != 0) goto L5a
            com.oplus.systemui.notification.lockscreen.config.CapsuleConfig r9 = com.oplus.systemui.notification.lockscreen.config.CapsuleConfig.INSTANCE
            r9.getClass()
            boolean r9 = com.oplus.systemui.notification.lockscreen.config.CapsuleConfig.isLightOs
            if (r9 == 0) goto L5b
            if (r7 == 0) goto L5a
            if (r7 != r3) goto L5b
        L5a:
            r2 = r0
        L5b:
            r5.isExtStateAnimFirstFrame = r2
            if (r8 != 0) goto L6f
            dagger.Lazy r5 = r5.nsslController
            java.lang.Object r5 = r5.get()
            com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayoutController r5 = (com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayoutController) r5
            com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayout r5 = r5.getView()
            r5.requestChildrenUpdate$1()
            return
        L6f:
            if (r7 == 0) goto L97
            if (r7 == r3) goto L97
            r8 = 2
            if (r6 != r0) goto L78
            if (r7 == r8) goto L97
        L78:
            if (r6 != r8) goto L7d
            if (r7 != r8) goto L7d
            goto L97
        L7d:
            r6 = 0
            r7 = 8
            java.lang.String r8 = "StackCardControl"
            java.lang.String r9 = "[show] unexpected requestChildrenUpdate case"
            com.oplusos.systemui.common.util.LogUtil.w$default(r1, r8, r9, r6, r7)
            dagger.Lazy r5 = r5.nsslController
            java.lang.Object r5 = r5.get()
            com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayoutController r5 = (com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayoutController) r5
            com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayout r5 = r5.getView()
            r5.requestChildrenUpdate$1()
            return
        L97:
            if (r7 != r3) goto L9c
            r6 = 20
            goto L9e
        L9c:
            r6 = 18
        L9e:
            dagger.Lazy r5 = r5.extNssl
            java.lang.Object r5 = r5.get()
            com.oplus.systemui.statusbar.notification.stack.NotificationStackScrollLayoutExtImpl r5 = (com.oplus.systemui.statusbar.notification.stack.NotificationStackScrollLayoutExtImpl) r5
            com.oplus.systemui.statusbar.notification.stack.NotificationStackScrollLayoutExtImpl.requestAnimateKgNotificationStateTransform$default(r5, r6)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.notification.lockscreen.stack.StackCardControl.show(int, int, boolean, java.lang.String):void");
    }

    @Override // com.oplus.systemui.notification.lockscreen.statemanager.ICardControl
    /* renamed from: switch */
    public void mo10309switch(int i, int i2, boolean z, String str) {
        int i3;
        NotificationStackScrollLayout view;
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
            StringBuilder sbM = FloatList$$ExternalSyntheticOutline0.m("[switch] ", i, i2, "->", " animate:");
            sbM.append(z);
            sbM.append(" from:");
            sbM.append(str);
            Log.d("SystemUi--Notification", "StackCardControl-->".concat(sbM.toString()));
        }
        if (!z) {
            ((NotificationStackScrollLayoutController) this.nsslController.get()).getView().requestChildrenUpdate$1();
            return;
        }
        Pair pair = TuplesKt.to(Integer.valueOf(i), Integer.valueOf(i2));
        if (Intrinsics.areEqual(pair, TuplesKt.to(0, 3))) {
            i3 = 22;
        } else if (Intrinsics.areEqual(pair, TuplesKt.to(3, 0))) {
            i3 = 23;
        } else {
            if (!Intrinsics.areEqual(pair, TuplesKt.to(0, 2)) && !Intrinsics.areEqual(pair, TuplesKt.to(2, 0)) && !Intrinsics.areEqual(pair, TuplesKt.to(2, 2)) && !Intrinsics.areEqual(pair, TuplesKt.to(3, 2)) && !Intrinsics.areEqual(pair, TuplesKt.to(2, 3))) {
                LogUtil.w$default(LogUtil.TAG_NOTIFICATION, TAG, MutableVectorKt$$ExternalSyntheticOutline0.m("[switch] unexpected invoke : ", i, i2, "->", ","), null, 8);
                ((NotificationStackScrollLayoutController) this.nsslController.get()).getView().requestChildrenUpdate$1();
                return;
            }
            i3 = 18;
        }
        ((NotificationStackScrollLayoutExtImpl) this.extNssl.get()).requestAnimateKgNotificationStateTransform(i3, ICardControlKt.getFilter());
        if (!StringsKt__StringsKt.contains((CharSequence) str, (CharSequence) "ExpandClicked:sinking_to_stack", false) || (view = ((NotificationStackScrollLayoutController) this.nsslController.get()).getView()) == null) {
            return;
        }
        view.postOnAnimation(this.pointRunnable);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:157:0x02e7  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0146  */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3, types: [kotlin.Pair] */
    /* JADX WARN: Type inference failed for: r1v9, types: [kotlin.Pair] */
    /* JADX WARN: Type inference failed for: r5v14 */
    /* JADX WARN: Type inference failed for: r5v15 */
    /* JADX WARN: Type inference failed for: r5v16, types: [kotlin.Pair] */
    /* JADX WARN: Type inference failed for: r5v17, types: [kotlin.Pair] */
    /* JADX WARN: Type inference failed for: r5v20, types: [kotlin.Pair] */
    /* JADX WARN: Type inference failed for: r9v1 */
    /* JADX WARN: Type inference failed for: r9v2, types: [kotlin.Pair] */
    /* JADX WARN: Type inference failed for: r9v3 */
    /* JADX WARN: Type inference failed for: r9v4 */
    /* JADX WARN: Type inference failed for: r9v5, types: [kotlin.Pair] */
    /* JADX WARN: Type inference failed for: r9v6 */
    @Override // com.oplus.systemui.notification.lockscreen.statemanager.ICardControl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void updateViewStateToExtState(int r21, java.util.List<? extends com.android.systemui.statusbar.notification.row.ExpandableView> r22) {
        /*
            Method dump skipped, instructions count: 894
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.notification.lockscreen.stack.StackCardControl.updateViewStateToExtState(int, java.util.List):void");
    }
}
