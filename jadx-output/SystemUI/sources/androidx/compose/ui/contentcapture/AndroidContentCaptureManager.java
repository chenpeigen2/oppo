package androidx.compose.ui.contentcapture;

import android.os.Handler;
import android.os.Looper;
import android.util.LongSparseArray;
import android.view.View;
import android.view.ViewStructure;
import android.view.autofill.AutofillId;
import android.view.contentcapture.ContentCaptureSession;
import android.view.translation.TranslationRequestValue;
import android.view.translation.TranslationResponseValue;
import android.view.translation.ViewTranslationRequest;
import android.view.translation.ViewTranslationResponse;
import androidx.collection.IntObjectMap;
import androidx.collection.IntObjectMapKt;
import androidx.collection.MutableIntObjectMap;
import androidx.collection.MutableScatterMap;
import androidx.compose.ui.autofill.AndroidAutofill$$ExternalSyntheticOutline0;
import androidx.compose.ui.contentcapture.ContentCaptureManager;
import androidx.compose.ui.platform.AndroidComposeView;
import androidx.compose.ui.platform.SemanticsNodeCopy;
import androidx.compose.ui.platform.coreshims.ContentCaptureSessionCompat;
import androidx.compose.ui.platform.coreshims.ViewCompatShims;
import androidx.compose.ui.platform.coreshims.ViewStructureCompat;
import androidx.compose.ui.semantics.AccessibilityAction;
import androidx.compose.ui.semantics.SemanticsActions;
import androidx.compose.ui.semantics.SemanticsConfiguration;
import androidx.compose.ui.semantics.SemanticsConfigurationKt;
import androidx.compose.ui.semantics.SemanticsNode;
import androidx.compose.ui.semantics.SemanticsNodeWithAdjustedBounds;
import androidx.compose.ui.semantics.SemanticsNode_androidKt;
import androidx.compose.ui.semantics.SemanticsOwnerKt;
import androidx.compose.ui.semantics.SemanticsProperties;
import androidx.compose.ui.semantics.SemanticsPropertyKey;
import androidx.compose.ui.text.AnnotatedString;
import androidx.compose.ui.util.ListUtilsKt;
import androidx.lifecycle.DefaultLifecycleObserver;
import androidx.lifecycle.LifecycleOwner;
import com.oplus.keyguard.security.view.OplusKeyguardSimInputViewController;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.channels.Channel;
import kotlinx.coroutines.channels.ChannelKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class AndroidContentCaptureManager implements DefaultLifecycleObserver, View.OnAttachStateChangeListener {
    public static final Companion Companion = new Companion();
    public static final String VIEW_STRUCTURE_BUNDLE_KEY_ADDITIONAL_INDEX = "android.view.ViewStructure.extra.EXTRA_VIEW_NODE_INDEX";
    public static final String VIEW_STRUCTURE_BUNDLE_KEY_TIMESTAMP = "android.view.contentcapture.EventTimestamp";
    public boolean checkingForSemanticsChanges;
    private final Runnable contentCaptureChangeChecker;
    private ContentCaptureSessionWrapper contentCaptureSession;
    public long currentSemanticsNodesSnapshotTimestampMillis;
    private Function0 onContentCaptureSession;
    private SemanticsNodeCopy previousSemanticsRoot;
    private final AndroidComposeView view;
    private final List<ContentCaptureEvent> bufferedEvents = new ArrayList();
    public final long SendRecurringContentCaptureEventsIntervalMillis = 100;
    private TranslateStatus translateStatus = TranslateStatus.SHOW_ORIGINAL;
    public boolean currentSemanticsNodesInvalidated = true;
    private final Channel boundsUpdateChannel = ChannelKt.Channel$default(1, 6, null);
    private final Handler legacyMainHandler = new Handler(Looper.getMainLooper());
    private IntObjectMap currentSemanticsNodes = IntObjectMapKt.intObjectMapOf();
    private MutableIntObjectMap previousSemanticsNodes = IntObjectMapKt.mutableIntObjectMapOf();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public final class Companion {
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    final class TranslateStatus {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ TranslateStatus[] $VALUES;
        public static final TranslateStatus SHOW_ORIGINAL;
        public static final TranslateStatus SHOW_TRANSLATED;

        static {
            TranslateStatus translateStatus = new TranslateStatus("SHOW_ORIGINAL", 0);
            SHOW_ORIGINAL = translateStatus;
            TranslateStatus translateStatus2 = new TranslateStatus("SHOW_TRANSLATED", 1);
            SHOW_TRANSLATED = translateStatus2;
            TranslateStatus[] translateStatusArr = {translateStatus, translateStatus2};
            $VALUES = translateStatusArr;
            $ENTRIES = EnumEntriesKt.enumEntries(translateStatusArr);
        }

        public static EnumEntries getEntries() {
            return $ENTRIES;
        }

        public static TranslateStatus valueOf(String str) {
            return (TranslateStatus) Enum.valueOf(TranslateStatus.class, str);
        }

        public static TranslateStatus[] values() {
            return (TranslateStatus[]) $VALUES.clone();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes5.dex */
    public final class ViewTranslationHelperMethods {
        public static final ViewTranslationHelperMethods INSTANCE = new ViewTranslationHelperMethods();

        public static void doTranslation(AndroidContentCaptureManager androidContentCaptureManager, LongSparseArray longSparseArray) {
            TranslationResponseValue value;
            CharSequence text;
            SemanticsNodeWithAdjustedBounds semanticsNodeWithAdjustedBounds;
            SemanticsNode semanticsNode;
            AccessibilityAction accessibilityAction;
            Function1 function1;
            int size = longSparseArray.size();
            for (int i = 0; i < size; i++) {
                long jKeyAt = longSparseArray.keyAt(i);
                ViewTranslationResponse viewTranslationResponse = (ViewTranslationResponse) longSparseArray.get(jKeyAt);
                if (viewTranslationResponse != null && (value = viewTranslationResponse.getValue("android:text")) != null && (text = value.getText()) != null && (semanticsNodeWithAdjustedBounds = (SemanticsNodeWithAdjustedBounds) androidContentCaptureManager.getCurrentSemanticsNodes$ui().get((int) jKeyAt)) != null && (semanticsNode = semanticsNodeWithAdjustedBounds.getSemanticsNode()) != null && (accessibilityAction = (AccessibilityAction) SemanticsConfigurationKt.getOrNull(semanticsNode.getUnmergedConfig$ui(), SemanticsActions.INSTANCE.getSetTextSubstitution())) != null && (function1 = (Function1) accessibilityAction.getAction()) != null) {
                }
            }
        }

        public final void onCreateVirtualViewTranslationRequests(AndroidContentCaptureManager androidContentCaptureManager, long[] jArr, int[] iArr, Consumer<ViewTranslationRequest> consumer) {
            SemanticsNode semanticsNode;
            String strFastJoinToString$default;
            for (long j : jArr) {
                SemanticsNodeWithAdjustedBounds semanticsNodeWithAdjustedBounds = (SemanticsNodeWithAdjustedBounds) androidContentCaptureManager.getCurrentSemanticsNodes$ui().get((int) j);
                if (semanticsNodeWithAdjustedBounds != null && (semanticsNode = semanticsNodeWithAdjustedBounds.getSemanticsNode()) != null) {
                    ViewTranslationRequest.Builder builder = new ViewTranslationRequest.Builder(androidContentCaptureManager.getView().getAutofillId(), semanticsNode.getId());
                    List list = (List) SemanticsConfigurationKt.getOrNull(semanticsNode.getUnmergedConfig$ui(), SemanticsProperties.INSTANCE.getText());
                    if (list != null && (strFastJoinToString$default = ListUtilsKt.fastJoinToString$default(list, OplusKeyguardSimInputViewController.LINE_BREAKS, null, 62)) != null) {
                        builder.setValue("android:text", TranslationRequestValue.forText(new AnnotatedString(strFastJoinToString$default)));
                        consumer.accept(builder.build());
                    }
                }
            }
        }

        public final void onVirtualViewTranslationResponses(AndroidContentCaptureManager androidContentCaptureManager, LongSparseArray<ViewTranslationResponse> longSparseArray) {
            if (Intrinsics.areEqual(Looper.getMainLooper().getThread(), Thread.currentThread())) {
                doTranslation(androidContentCaptureManager, longSparseArray);
                return;
            }
            AndroidComposeView view = androidContentCaptureManager.getView();
            AndroidContentCaptureManager$ViewTranslationHelperMethods$$ExternalSyntheticLambda0 androidContentCaptureManager$ViewTranslationHelperMethods$$ExternalSyntheticLambda0 = new AndroidContentCaptureManager$ViewTranslationHelperMethods$$ExternalSyntheticLambda0();
            androidContentCaptureManager$ViewTranslationHelperMethods$$ExternalSyntheticLambda0.f$0 = androidContentCaptureManager;
            androidContentCaptureManager$ViewTranslationHelperMethods$$ExternalSyntheticLambda0.f$1 = longSparseArray;
            VarHandle.storeStoreFence();
            view.post(androidContentCaptureManager$ViewTranslationHelperMethods$$ExternalSyntheticLambda0);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0070  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void $r8$lambda$1XDFQ87DMU0Pr1CSBqiV4PdF6bM(androidx.compose.ui.contentcapture.AndroidContentCaptureManager r18) {
        /*
            r0 = r18
            boolean r1 = r0.isEnabled$ui()
            if (r1 != 0) goto L9
            return
        L9:
            java.lang.String r1 = "ContentCapture:changeChecker"
            android.os.Trace.beginSection(r1)
            androidx.compose.ui.platform.AndroidComposeView r1 = r0.view     // Catch: java.lang.Throwable -> La1
            androidx.compose.ui.node.Owner$Companion r2 = androidx.compose.ui.node.Owner.Companion     // Catch: java.lang.Throwable -> La1
            r2 = 1
            r1.measureAndLayout(r2)     // Catch: java.lang.Throwable -> La1
            androidx.collection.MutableIntObjectMap r1 = r0.previousSemanticsNodes     // Catch: java.lang.Throwable -> La1
            int[] r2 = r1.keys     // Catch: java.lang.Throwable -> La1
            long[] r1 = r1.metadata     // Catch: java.lang.Throwable -> La1
            int r3 = r1.length     // Catch: java.lang.Throwable -> La1
            int r3 = r3 + (-2)
            r4 = 0
            if (r3 < 0) goto L75
            r5 = r4
        L23:
            r6 = r1[r5]     // Catch: java.lang.Throwable -> La1
            long r8 = ~r6     // Catch: java.lang.Throwable -> La1
            r10 = 7
            long r8 = r8 << r10
            long r8 = r8 & r6
            r10 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r8 = r8 & r10
            int r8 = (r8 > r10 ? 1 : (r8 == r10 ? 0 : -1))
            if (r8 == 0) goto L70
            int r8 = r5 - r3
            int r8 = ~r8     // Catch: java.lang.Throwable -> La1
            int r8 = r8 >>> 31
            r9 = 8
            int r8 = 8 - r8
            r10 = r4
        L3d:
            if (r10 >= r8) goto L6e
            r11 = 255(0xff, double:1.26E-321)
            long r11 = r11 & r6
            r13 = 128(0x80, double:6.3E-322)
            int r11 = (r11 > r13 ? 1 : (r11 == r13 ? 0 : -1))
            if (r11 >= 0) goto L6a
            int r11 = r5 << 3
            int r11 = r11 + r10
            r13 = r2[r11]     // Catch: java.lang.Throwable -> La1
            androidx.collection.IntObjectMap r11 = r0.getCurrentSemanticsNodes$ui()     // Catch: java.lang.Throwable -> La1
            boolean r11 = r11.containsKey(r13)     // Catch: java.lang.Throwable -> La1
            if (r11 != 0) goto L6a
            java.util.List<androidx.compose.ui.contentcapture.ContentCaptureEvent> r11 = r0.bufferedEvents     // Catch: java.lang.Throwable -> La1
            androidx.compose.ui.contentcapture.ContentCaptureEvent r12 = new androidx.compose.ui.contentcapture.ContentCaptureEvent     // Catch: java.lang.Throwable -> La1
            long r14 = r0.currentSemanticsNodesSnapshotTimestampMillis     // Catch: java.lang.Throwable -> La1
            androidx.compose.ui.contentcapture.ContentCaptureEventType r16 = androidx.compose.ui.contentcapture.ContentCaptureEventType.VIEW_DISAPPEAR     // Catch: java.lang.Throwable -> La1
            r17 = 0
            r12.<init>(r13, r14, r16, r17)     // Catch: java.lang.Throwable -> La1
            r11.add(r12)     // Catch: java.lang.Throwable -> La1
            r0.notifySubtreeStateChangeIfNeeded()     // Catch: java.lang.Throwable -> La1
        L6a:
            long r6 = r6 >> r9
            int r10 = r10 + 1
            goto L3d
        L6e:
            if (r8 != r9) goto L75
        L70:
            if (r5 == r3) goto L75
            int r5 = r5 + 1
            goto L23
        L75:
            java.lang.String r1 = "ContentCapture:sendAppearEvents"
            android.os.Trace.beginSection(r1)     // Catch: java.lang.Throwable -> La1
            androidx.compose.ui.platform.AndroidComposeView r1 = r0.view     // Catch: java.lang.Throwable -> L9c
            androidx.compose.ui.semantics.SemanticsOwner r1 = r1.getSemanticsOwner()     // Catch: java.lang.Throwable -> L9c
            androidx.compose.ui.semantics.SemanticsNode r1 = r1.getUnmergedRootSemanticsNode()     // Catch: java.lang.Throwable -> L9c
            androidx.compose.ui.platform.SemanticsNodeCopy r2 = r0.previousSemanticsRoot     // Catch: java.lang.Throwable -> L9c
            r0.sendContentCaptureAppearEvents(r1, r2)     // Catch: java.lang.Throwable -> L9c
            android.os.Trace.endSection()     // Catch: java.lang.Throwable -> La1
            androidx.collection.IntObjectMap r1 = r0.getCurrentSemanticsNodes$ui()     // Catch: java.lang.Throwable -> La1
            r0.checkForContentCapturePropertyChanges(r1)     // Catch: java.lang.Throwable -> La1
            r0.updateSemanticsCopy()     // Catch: java.lang.Throwable -> La1
            r0.checkingForSemanticsChanges = r4     // Catch: java.lang.Throwable -> La1
            android.os.Trace.endSection()
            return
        L9c:
            r0 = move-exception
            android.os.Trace.endSection()     // Catch: java.lang.Throwable -> La1
            throw r0     // Catch: java.lang.Throwable -> La1
        La1:
            r0 = move-exception
            android.os.Trace.endSection()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.contentcapture.AndroidContentCaptureManager.$r8$lambda$1XDFQ87DMU0Pr1CSBqiV4PdF6bM(androidx.compose.ui.contentcapture.AndroidContentCaptureManager):void");
    }

    public AndroidContentCaptureManager(AndroidComposeView androidComposeView, Function0 function0) {
        this.view = androidComposeView;
        this.onContentCaptureSession = function0;
        this.previousSemanticsRoot = new SemanticsNodeCopy(androidComposeView.getSemanticsOwner().getUnmergedRootSemanticsNode(), IntObjectMapKt.intObjectMapOf());
        AndroidContentCaptureManager$$ExternalSyntheticLambda0 androidContentCaptureManager$$ExternalSyntheticLambda0 = new AndroidContentCaptureManager$$ExternalSyntheticLambda0();
        androidContentCaptureManager$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.contentCaptureChangeChecker = androidContentCaptureManager$$ExternalSyntheticLambda0;
    }

    public static /* synthetic */ void getContentCaptureSession$ui$annotations() {
    }

    public static /* synthetic */ void getHandler$ui$annotations() {
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x0088, code lost:
    
        if (kotlinx.coroutines.DelayKt.delay(r5, r0) == r1) goto L32;
     */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0057 A[PHI: r2 r8
  0x0057: PHI (r2v1 kotlinx.coroutines.channels.ChannelIterator) = (r2v4 kotlinx.coroutines.channels.ChannelIterator), (r2v7 kotlinx.coroutines.channels.ChannelIterator) binds: [B:19:0x0054, B:16:0x0038] A[DONT_GENERATE, DONT_INLINE]
  0x0057: PHI (r8v4 java.lang.Object) = (r8v11 java.lang.Object), (r8v1 java.lang.Object) binds: [B:19:0x0054, B:16:0x0038] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:31:0x0088 -> B:13:0x002f). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object boundsUpdatesEventLoop$ui(kotlin.coroutines.Continuation r8) {
        /*
            r7 = this;
            boolean r0 = r8 instanceof androidx.compose.ui.contentcapture.AndroidContentCaptureManager$boundsUpdatesEventLoop$1
            if (r0 == 0) goto L13
            r0 = r8
            androidx.compose.ui.contentcapture.AndroidContentCaptureManager$boundsUpdatesEventLoop$1 r0 = (androidx.compose.ui.contentcapture.AndroidContentCaptureManager$boundsUpdatesEventLoop$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            androidx.compose.ui.contentcapture.AndroidContentCaptureManager$boundsUpdatesEventLoop$1 r0 = new androidx.compose.ui.contentcapture.AndroidContentCaptureManager$boundsUpdatesEventLoop$1
            r0.<init>(r7, r8)
        L18:
            java.lang.Object r8 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L40
            if (r2 == r4) goto L38
            if (r2 != r3) goto L31
            java.lang.Object r2 = r0.L$0
            kotlinx.coroutines.channels.ChannelIterator r2 = (kotlinx.coroutines.channels.ChannelIterator) r2
            kotlin.ResultKt.throwOnFailure(r8)
        L2f:
            r8 = r2
            goto L49
        L31:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r7)
            r7 = 0
            return r7
        L38:
            java.lang.Object r2 = r0.L$0
            kotlinx.coroutines.channels.ChannelIterator r2 = (kotlinx.coroutines.channels.ChannelIterator) r2
            kotlin.ResultKt.throwOnFailure(r8)
            goto L57
        L40:
            kotlin.ResultKt.throwOnFailure(r8)
            kotlinx.coroutines.channels.Channel r8 = r7.boundsUpdateChannel
            kotlinx.coroutines.channels.ChannelIterator r8 = r8.iterator()
        L49:
            r0.L$0 = r8
            r0.label = r4
            r2 = r8
            kotlinx.coroutines.channels.BufferedChannel$BufferedChannelIterator r2 = (kotlinx.coroutines.channels.BufferedChannel.BufferedChannelIterator) r2
            java.lang.Object r8 = r2.hasNext(r0)
            if (r8 != r1) goto L57
            goto L8a
        L57:
            java.lang.Boolean r8 = (java.lang.Boolean) r8
            boolean r8 = r8.booleanValue()
            if (r8 == 0) goto L8b
            kotlinx.coroutines.channels.BufferedChannel$BufferedChannelIterator r2 = (kotlinx.coroutines.channels.BufferedChannel.BufferedChannelIterator) r2
            r2.next()
            boolean r8 = r7.isEnabled$ui()
            if (r8 == 0) goto L6d
            r7.notifyContentCaptureChanges()
        L6d:
            android.os.Handler r8 = r7.getHandler$ui()
            boolean r5 = r7.checkingForSemanticsChanges
            if (r5 != 0) goto L7e
            if (r8 == 0) goto L7e
            r7.checkingForSemanticsChanges = r4
            java.lang.Runnable r5 = r7.contentCaptureChangeChecker
            r8.post(r5)
        L7e:
            long r5 = r7.SendRecurringContentCaptureEventsIntervalMillis
            r0.L$0 = r2
            r0.label = r3
            java.lang.Object r8 = kotlinx.coroutines.DelayKt.delay(r5, r0)
            if (r8 != r1) goto L2f
        L8a:
            return r1
        L8b:
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.contentcapture.AndroidContentCaptureManager.boundsUpdatesEventLoop$ui(kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void checkForContentCapturePropertyChanges(IntObjectMap intObjectMap) {
        int[] iArr;
        long[] jArr;
        int[] iArr2;
        long[] jArr2;
        long j;
        char c;
        long j2;
        int i;
        long[] jArr3;
        long[] jArr4;
        SemanticsNode semanticsNode;
        int i2;
        long[] jArr5;
        SemanticsNode semanticsNode2;
        long j3;
        AndroidContentCaptureManager androidContentCaptureManager = this;
        IntObjectMap intObjectMap2 = intObjectMap;
        int[] iArr3 = intObjectMap2.keys;
        long[] jArr6 = intObjectMap2.metadata;
        int length = jArr6.length - 2;
        if (length < 0) {
            return;
        }
        int i3 = 0;
        while (true) {
            long j4 = jArr6[i3];
            char c2 = 7;
            long j5 = -9187201950435737472L;
            if ((((~j4) << 7) & j4 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i4 = 8;
                int i5 = 8 - ((~(i3 - length)) >>> 31);
                int i6 = 0;
                while (i6 < i5) {
                    if ((j4 & 255) < 128) {
                        int i7 = iArr3[(i3 << 3) + i6];
                        c = c2;
                        SemanticsNodeCopy semanticsNodeCopy = (SemanticsNodeCopy) androidContentCaptureManager.previousSemanticsNodes.get(i7);
                        SemanticsNodeWithAdjustedBounds semanticsNodeWithAdjustedBounds = (SemanticsNodeWithAdjustedBounds) intObjectMap2.get(i7);
                        SemanticsNode semanticsNode3 = semanticsNodeWithAdjustedBounds != null ? semanticsNodeWithAdjustedBounds.getSemanticsNode() : null;
                        if (semanticsNode3 == null) {
                            throw AndroidAutofill$$ExternalSyntheticOutline0.m("no value for specified key");
                        }
                        if (semanticsNodeCopy == null) {
                            MutableScatterMap props$ui = semanticsNode3.getUnmergedConfig$ui().getProps$ui();
                            j2 = j5;
                            Object[] objArr = props$ui.keys;
                            long[] jArr7 = props$ui.metadata;
                            int length2 = jArr7.length - 2;
                            if (length2 >= 0) {
                                int i8 = 0;
                                int i9 = i4;
                                while (true) {
                                    long j6 = jArr7[i8];
                                    iArr2 = iArr3;
                                    if ((((~j6) << c) & j6 & j2) != j2) {
                                        int i10 = 8 - ((~(i8 - length2)) >>> 31);
                                        int i11 = 0;
                                        while (i11 < i10) {
                                            if ((j6 & 255) < 128) {
                                                i2 = i11;
                                                SemanticsPropertyKey semanticsPropertyKey = (SemanticsPropertyKey) objArr[(i8 << 3) + i11];
                                                SemanticsProperties semanticsProperties = SemanticsProperties.INSTANCE;
                                                jArr5 = jArr6;
                                                if (Intrinsics.areEqual(semanticsPropertyKey, semanticsProperties.getText())) {
                                                    List list = (List) SemanticsConfigurationKt.getOrNull(semanticsNode3.getUnmergedConfig$ui(), semanticsProperties.getText());
                                                    AnnotatedString annotatedString = list != null ? (AnnotatedString) CollectionsKt___CollectionsKt.firstOrNull(list) : null;
                                                    int id = semanticsNode3.getId();
                                                    String strValueOf = String.valueOf(annotatedString);
                                                    semanticsNode2 = semanticsNode3;
                                                    ContentCaptureSessionWrapper contentCaptureSessionWrapper = androidContentCaptureManager.contentCaptureSession;
                                                    if (contentCaptureSessionWrapper != null) {
                                                        j3 = j4;
                                                        ContentCaptureSessionCompat contentCaptureSessionCompat = (ContentCaptureSessionCompat) contentCaptureSessionWrapper;
                                                        AutofillId autofillIdNewAutofillId = contentCaptureSessionCompat.newAutofillId(id);
                                                        if (autofillIdNewAutofillId == null) {
                                                            throw AndroidAutofill$$ExternalSyntheticOutline0.m("Invalid content capture ID");
                                                        }
                                                        contentCaptureSessionCompat.notifyViewTextChanged(autofillIdNewAutofillId, strValueOf);
                                                    }
                                                    j6 >>= i9;
                                                    i11 = i2 + 1;
                                                    semanticsNode3 = semanticsNode2;
                                                    jArr6 = jArr5;
                                                    j4 = j3;
                                                }
                                                j3 = j4;
                                                j6 >>= i9;
                                                i11 = i2 + 1;
                                                semanticsNode3 = semanticsNode2;
                                                jArr6 = jArr5;
                                                j4 = j3;
                                            } else {
                                                i2 = i11;
                                                jArr5 = jArr6;
                                            }
                                            semanticsNode2 = semanticsNode3;
                                            j3 = j4;
                                            j6 >>= i9;
                                            i11 = i2 + 1;
                                            semanticsNode3 = semanticsNode2;
                                            jArr6 = jArr5;
                                            j4 = j3;
                                        }
                                        jArr2 = jArr6;
                                        semanticsNode = semanticsNode3;
                                        j = j4;
                                        if (i10 != i9) {
                                            break;
                                        }
                                    } else {
                                        jArr2 = jArr6;
                                        semanticsNode = semanticsNode3;
                                        j = j4;
                                    }
                                    if (i8 == length2) {
                                        break;
                                    }
                                    i8++;
                                    iArr3 = iArr2;
                                    semanticsNode3 = semanticsNode;
                                    jArr6 = jArr2;
                                    j4 = j;
                                    i9 = 8;
                                }
                            } else {
                                iArr2 = iArr3;
                                jArr2 = jArr6;
                                j = j4;
                            }
                        } else {
                            iArr2 = iArr3;
                            jArr2 = jArr6;
                            SemanticsNode semanticsNode4 = semanticsNode3;
                            j = j4;
                            j2 = j5;
                            MutableScatterMap props$ui2 = semanticsNode4.getUnmergedConfig$ui().getProps$ui();
                            Object[] objArr2 = props$ui2.keys;
                            long[] jArr8 = props$ui2.metadata;
                            int length3 = jArr8.length - 2;
                            if (length3 >= 0) {
                                int i12 = 0;
                                while (true) {
                                    long j7 = jArr8[i12];
                                    if ((((~j7) << c) & j7 & j2) != j2) {
                                        int i13 = 8 - ((~(i12 - length3)) >>> 31);
                                        int i14 = 0;
                                        while (i14 < i13) {
                                            if ((j7 & 255) < 128) {
                                                SemanticsPropertyKey semanticsPropertyKey2 = (SemanticsPropertyKey) objArr2[(i12 << 3) + i14];
                                                SemanticsProperties semanticsProperties2 = SemanticsProperties.INSTANCE;
                                                jArr4 = jArr8;
                                                if (Intrinsics.areEqual(semanticsPropertyKey2, semanticsProperties2.getText())) {
                                                    List list2 = (List) SemanticsConfigurationKt.getOrNull(semanticsNodeCopy.getUnmergedConfig(), semanticsProperties2.getText());
                                                    AnnotatedString annotatedString2 = list2 != null ? (AnnotatedString) CollectionsKt___CollectionsKt.firstOrNull(list2) : null;
                                                    List list3 = (List) SemanticsConfigurationKt.getOrNull(semanticsNode4.getUnmergedConfig$ui(), semanticsProperties2.getText());
                                                    AnnotatedString annotatedString3 = list3 != null ? (AnnotatedString) CollectionsKt___CollectionsKt.firstOrNull(list3) : null;
                                                    if (!Intrinsics.areEqual(annotatedString2, annotatedString3)) {
                                                        int id2 = semanticsNode4.getId();
                                                        String strValueOf2 = String.valueOf(annotatedString3);
                                                        ContentCaptureSessionWrapper contentCaptureSessionWrapper2 = androidContentCaptureManager.contentCaptureSession;
                                                        if (contentCaptureSessionWrapper2 != null) {
                                                            ContentCaptureSessionCompat contentCaptureSessionCompat2 = (ContentCaptureSessionCompat) contentCaptureSessionWrapper2;
                                                            AutofillId autofillIdNewAutofillId2 = contentCaptureSessionCompat2.newAutofillId(id2);
                                                            if (autofillIdNewAutofillId2 == null) {
                                                                throw AndroidAutofill$$ExternalSyntheticOutline0.m("Invalid content capture ID");
                                                            }
                                                            contentCaptureSessionCompat2.notifyViewTextChanged(autofillIdNewAutofillId2, strValueOf2);
                                                        }
                                                    }
                                                }
                                            } else {
                                                jArr4 = jArr8;
                                            }
                                            j7 >>= 8;
                                            i14++;
                                            androidContentCaptureManager = this;
                                            jArr8 = jArr4;
                                        }
                                        jArr3 = jArr8;
                                        if (i13 != 8) {
                                            break;
                                        }
                                    } else {
                                        jArr3 = jArr8;
                                    }
                                    if (i12 == length3) {
                                        break;
                                    }
                                    i12++;
                                    androidContentCaptureManager = this;
                                    jArr8 = jArr3;
                                }
                            }
                        }
                        i = 8;
                    } else {
                        iArr2 = iArr3;
                        jArr2 = jArr6;
                        j = j4;
                        c = c2;
                        j2 = j5;
                        i = i4;
                    }
                    j4 = j >> i;
                    i6++;
                    intObjectMap2 = intObjectMap;
                    i4 = i;
                    c2 = c;
                    j5 = j2;
                    iArr3 = iArr2;
                    jArr6 = jArr2;
                    androidContentCaptureManager = this;
                }
                iArr = iArr3;
                jArr = jArr6;
                if (i5 != i4) {
                    return;
                }
            } else {
                iArr = iArr3;
                jArr = jArr6;
            }
            if (i3 == length) {
                return;
            }
            i3++;
            androidContentCaptureManager = this;
            intObjectMap2 = intObjectMap;
            iArr3 = iArr;
            jArr6 = jArr;
        }
    }

    public final void fastForEachReplacedVisibleChildren(SemanticsNode semanticsNode, Function2 function2) {
        List<SemanticsNode> replacedChildren$ui = semanticsNode.getReplacedChildren$ui();
        int size = replacedChildren$ui.size();
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            SemanticsNode semanticsNode2 = replacedChildren$ui.get(i2);
            if (getCurrentSemanticsNodes$ui().containsKey(semanticsNode2.getId())) {
                function2.invoke(Integer.valueOf(i), semanticsNode2);
                i++;
            }
        }
    }

    public final ContentCaptureSessionWrapper getContentCaptureSession$ui() {
        return this.contentCaptureSession;
    }

    public final IntObjectMap getCurrentSemanticsNodes$ui() {
        if (this.currentSemanticsNodesInvalidated) {
            this.currentSemanticsNodesInvalidated = false;
            this.currentSemanticsNodes = SemanticsOwnerKt.getAllUncoveredSemanticsNodesToIntObjectMap(this.view.getSemanticsOwner(), -1, new Function1() { // from class: androidx.compose.ui.contentcapture.AndroidContentCaptureManager$currentSemanticsNodes$1
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Boolean.valueOf(SemanticsNode_androidKt.isAccessibilityIgnoredLink((SemanticsNode) obj));
                }
            });
            this.currentSemanticsNodesSnapshotTimestampMillis = System.currentTimeMillis();
        }
        return this.currentSemanticsNodes;
    }

    public final Handler getHandler$ui() {
        return this.view.getHandler();
    }

    public final Function0 getOnContentCaptureSession() {
        return this.onContentCaptureSession;
    }

    public final AndroidComposeView getView() {
        return this.view;
    }

    public final boolean isEnabled$ui() {
        ContentCaptureManager.Companion.getClass();
        return ContentCaptureManager.Companion.isEnabled && this.contentCaptureSession != null;
    }

    public final void notifyContentCaptureChanges() {
        ContentCaptureSessionWrapper contentCaptureSessionWrapper = this.contentCaptureSession;
        if (contentCaptureSessionWrapper == null || this.bufferedEvents.isEmpty()) {
            return;
        }
        List<ContentCaptureEvent> list = this.bufferedEvents;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            ContentCaptureEvent contentCaptureEvent = list.get(i);
            int iOrdinal = contentCaptureEvent.getType().ordinal();
            if (iOrdinal == 0) {
                ViewStructureCompat structureCompat = contentCaptureEvent.getStructureCompat();
                if (structureCompat != null) {
                    ((ContentCaptureSessionCompat) contentCaptureSessionWrapper).notifyViewAppeared((ViewStructure) structureCompat.mWrappedObj);
                }
            } else {
                if (iOrdinal != 1) {
                    LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                    return;
                }
                ContentCaptureSessionCompat contentCaptureSessionCompat = (ContentCaptureSessionCompat) contentCaptureSessionWrapper;
                AutofillId autofillIdNewAutofillId = contentCaptureSessionCompat.newAutofillId(contentCaptureEvent.getId());
                if (autofillIdNewAutofillId != null) {
                    contentCaptureSessionCompat.notifyViewDisappeared(autofillIdNewAutofillId);
                }
            }
        }
        ContentCaptureSessionCompat contentCaptureSessionCompat2 = (ContentCaptureSessionCompat) contentCaptureSessionWrapper;
        ((ContentCaptureSession) contentCaptureSessionCompat2.mWrappedObj).notifyViewsDisappeared((AutofillId) ViewCompatShims.getAutofillId(contentCaptureSessionCompat2.mView).mWrappedObj, new long[]{Long.MIN_VALUE});
        this.bufferedEvents.clear();
    }

    public final void notifySubtreeStateChangeIfNeeded() {
        this.boundsUpdateChannel.mo11133trySendJP2dKIU(Unit.INSTANCE);
    }

    public final void onClearTranslation$ui() {
        AccessibilityAction accessibilityAction;
        Function0 function0;
        this.translateStatus = TranslateStatus.SHOW_ORIGINAL;
        IntObjectMap currentSemanticsNodes$ui = getCurrentSemanticsNodes$ui();
        Object[] objArr = currentSemanticsNodes$ui.values;
        long[] jArr = currentSemanticsNodes$ui.metadata;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i = 0;
        while (true) {
            long j = jArr[i];
            if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                int i2 = 8 - ((~(i - length)) >>> 31);
                for (int i3 = 0; i3 < i2; i3++) {
                    if ((255 & j) < 128) {
                        SemanticsConfiguration unmergedConfig$ui = ((SemanticsNodeWithAdjustedBounds) objArr[(i << 3) + i3]).getSemanticsNode().getUnmergedConfig$ui();
                        if (SemanticsConfigurationKt.getOrNull(unmergedConfig$ui, SemanticsProperties.INSTANCE.getIsShowingTextSubstitution()) != null && (accessibilityAction = (AccessibilityAction) SemanticsConfigurationKt.getOrNull(unmergedConfig$ui, SemanticsActions.INSTANCE.getClearTextSubstitution())) != null && (function0 = (Function0) accessibilityAction.getAction()) != null) {
                        }
                    }
                    j >>= 8;
                }
                if (i2 != 8) {
                    return;
                }
            }
            if (i == length) {
                return;
            } else {
                i++;
            }
        }
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public /* bridge */ /* synthetic */ void onCreate(LifecycleOwner lifecycleOwner) {
        super.onCreate(lifecycleOwner);
    }

    public final void onCreateVirtualViewTranslationRequests$ui(long[] jArr, int[] iArr, Consumer<ViewTranslationRequest> consumer) {
        ViewTranslationHelperMethods.INSTANCE.onCreateVirtualViewTranslationRequests(this, jArr, iArr, consumer);
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public /* bridge */ /* synthetic */ void onDestroy(LifecycleOwner lifecycleOwner) {
        super.onDestroy(lifecycleOwner);
    }

    public final void onHideTranslation$ui() {
        AccessibilityAction accessibilityAction;
        Function1 function1;
        this.translateStatus = TranslateStatus.SHOW_ORIGINAL;
        IntObjectMap currentSemanticsNodes$ui = getCurrentSemanticsNodes$ui();
        Object[] objArr = currentSemanticsNodes$ui.values;
        long[] jArr = currentSemanticsNodes$ui.metadata;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i = 0;
        while (true) {
            long j = jArr[i];
            if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                int i2 = 8 - ((~(i - length)) >>> 31);
                for (int i3 = 0; i3 < i2; i3++) {
                    if ((255 & j) < 128) {
                        SemanticsConfiguration unmergedConfig$ui = ((SemanticsNodeWithAdjustedBounds) objArr[(i << 3) + i3]).getSemanticsNode().getUnmergedConfig$ui();
                        if (Intrinsics.areEqual(SemanticsConfigurationKt.getOrNull(unmergedConfig$ui, SemanticsProperties.INSTANCE.getIsShowingTextSubstitution()), Boolean.TRUE) && (accessibilityAction = (AccessibilityAction) SemanticsConfigurationKt.getOrNull(unmergedConfig$ui, SemanticsActions.INSTANCE.getShowTextSubstitution())) != null && (function1 = (Function1) accessibilityAction.getAction()) != null) {
                        }
                    }
                    j >>= 8;
                }
                if (i2 != 8) {
                    return;
                }
            }
            if (i == length) {
                return;
            } else {
                i++;
            }
        }
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public /* bridge */ /* synthetic */ void onPause(LifecycleOwner lifecycleOwner) {
        super.onPause(lifecycleOwner);
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public /* bridge */ /* synthetic */ void onResume(LifecycleOwner lifecycleOwner) {
        super.onResume(lifecycleOwner);
    }

    public final void onSemanticsChange$ui() {
        this.currentSemanticsNodesInvalidated = true;
        Handler handler$ui = getHandler$ui();
        if (!isEnabled$ui() || this.checkingForSemanticsChanges || handler$ui == null) {
            return;
        }
        this.checkingForSemanticsChanges = true;
        handler$ui.post(this.contentCaptureChangeChecker);
    }

    public final void onShowTranslation$ui() {
        AccessibilityAction accessibilityAction;
        Function1 function1;
        this.translateStatus = TranslateStatus.SHOW_TRANSLATED;
        IntObjectMap currentSemanticsNodes$ui = getCurrentSemanticsNodes$ui();
        Object[] objArr = currentSemanticsNodes$ui.values;
        long[] jArr = currentSemanticsNodes$ui.metadata;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i = 0;
        while (true) {
            long j = jArr[i];
            if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                int i2 = 8 - ((~(i - length)) >>> 31);
                for (int i3 = 0; i3 < i2; i3++) {
                    if ((255 & j) < 128) {
                        SemanticsConfiguration unmergedConfig$ui = ((SemanticsNodeWithAdjustedBounds) objArr[(i << 3) + i3]).getSemanticsNode().getUnmergedConfig$ui();
                        if (Intrinsics.areEqual(SemanticsConfigurationKt.getOrNull(unmergedConfig$ui, SemanticsProperties.INSTANCE.getIsShowingTextSubstitution()), Boolean.FALSE) && (accessibilityAction = (AccessibilityAction) SemanticsConfigurationKt.getOrNull(unmergedConfig$ui, SemanticsActions.INSTANCE.getShowTextSubstitution())) != null && (function1 = (Function1) accessibilityAction.getAction()) != null) {
                        }
                    }
                    j >>= 8;
                }
                if (i2 != 8) {
                    return;
                }
            }
            if (i == length) {
                return;
            } else {
                i++;
            }
        }
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public void onStart(LifecycleOwner lifecycleOwner) {
        this.contentCaptureSession = (ContentCaptureSessionWrapper) this.onContentCaptureSession.invoke();
        updateBuffersOnAppeared(-1, this.view.getSemanticsOwner().getUnmergedRootSemanticsNode());
        notifyContentCaptureChanges();
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public void onStop(LifecycleOwner lifecycleOwner) {
        updateBuffersOnDisappeared(this.view.getSemanticsOwner().getUnmergedRootSemanticsNode());
        notifyContentCaptureChanges();
        this.contentCaptureSession = null;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(View view) {
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View view) {
        Handler handler$ui = getHandler$ui();
        handler$ui.getClass();
        handler$ui.removeCallbacks(this.contentCaptureChangeChecker);
        this.contentCaptureSession = null;
    }

    public final void onVirtualViewTranslationResponses$ui(AndroidContentCaptureManager androidContentCaptureManager, LongSparseArray<ViewTranslationResponse> longSparseArray) {
        ViewTranslationHelperMethods.INSTANCE.onVirtualViewTranslationResponses(androidContentCaptureManager, longSparseArray);
    }

    public final void sendContentCaptureAppearEvents(SemanticsNode semanticsNode, final SemanticsNodeCopy semanticsNodeCopy) {
        fastForEachReplacedVisibleChildren(semanticsNode, new Function2() { // from class: androidx.compose.ui.contentcapture.AndroidContentCaptureManager.sendContentCaptureAppearEvents.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                int iIntValue = ((Number) obj).intValue();
                SemanticsNode semanticsNode2 = (SemanticsNode) obj2;
                if (!semanticsNodeCopy.getChildren().contains(semanticsNode2.getId())) {
                    this.updateBuffersOnAppeared(iIntValue, semanticsNode2);
                    this.notifySubtreeStateChangeIfNeeded();
                }
                return Unit.INSTANCE;
            }
        });
        List<SemanticsNode> replacedChildren$ui = semanticsNode.getReplacedChildren$ui();
        int size = replacedChildren$ui.size();
        for (int i = 0; i < size; i++) {
            SemanticsNode semanticsNode2 = replacedChildren$ui.get(i);
            if (getCurrentSemanticsNodes$ui().containsKey(semanticsNode2.getId()) && this.previousSemanticsNodes.containsKey(semanticsNode2.getId())) {
                Object obj = this.previousSemanticsNodes.get(semanticsNode2.getId());
                if (obj == null) {
                    throw AndroidAutofill$$ExternalSyntheticOutline0.m("node not present in pruned tree before this change");
                }
                sendContentCaptureAppearEvents(semanticsNode2, (SemanticsNodeCopy) obj);
            }
        }
    }

    public final void setContentCaptureSession$ui(ContentCaptureSessionWrapper contentCaptureSessionWrapper) {
        this.contentCaptureSession = contentCaptureSessionWrapper;
    }

    public final void setCurrentSemanticsNodes$ui(IntObjectMap intObjectMap) {
        this.currentSemanticsNodes = intObjectMap;
    }

    public final void setOnContentCaptureSession(Function0 function0) {
        this.onContentCaptureSession = function0;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0079  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void updateBuffersOnAppeared(int r13, androidx.compose.ui.semantics.SemanticsNode r14) {
        /*
            Method dump skipped, instructions count: 446
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.contentcapture.AndroidContentCaptureManager.updateBuffersOnAppeared(int, androidx.compose.ui.semantics.SemanticsNode):void");
    }

    public final void updateBuffersOnDisappeared(SemanticsNode semanticsNode) {
        if (isEnabled$ui()) {
            this.bufferedEvents.add(new ContentCaptureEvent(semanticsNode.getId(), this.currentSemanticsNodesSnapshotTimestampMillis, ContentCaptureEventType.VIEW_DISAPPEAR, null));
            List<SemanticsNode> replacedChildren$ui = semanticsNode.getReplacedChildren$ui();
            int size = replacedChildren$ui.size();
            for (int i = 0; i < size; i++) {
                updateBuffersOnDisappeared(replacedChildren$ui.get(i));
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x005d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void updateSemanticsCopy() {
        /*
            r16 = this;
            r0 = r16
            androidx.collection.MutableIntObjectMap r1 = r0.previousSemanticsNodes
            r1.clear()
            androidx.collection.IntObjectMap r1 = r0.getCurrentSemanticsNodes$ui()
            int[] r2 = r1.keys
            java.lang.Object[] r3 = r1.values
            long[] r1 = r1.metadata
            int r4 = r1.length
            int r4 = r4 + (-2)
            if (r4 < 0) goto L62
            r6 = 0
        L17:
            r7 = r1[r6]
            long r9 = ~r7
            r11 = 7
            long r9 = r9 << r11
            long r9 = r9 & r7
            r11 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r9 = r9 & r11
            int r9 = (r9 > r11 ? 1 : (r9 == r11 ? 0 : -1))
            if (r9 == 0) goto L5d
            int r9 = r6 - r4
            int r9 = ~r9
            int r9 = r9 >>> 31
            r10 = 8
            int r9 = 8 - r9
            r11 = 0
        L31:
            if (r11 >= r9) goto L5b
            r12 = 255(0xff, double:1.26E-321)
            long r12 = r12 & r7
            r14 = 128(0x80, double:6.3E-322)
            int r12 = (r12 > r14 ? 1 : (r12 == r14 ? 0 : -1))
            if (r12 >= 0) goto L57
            int r12 = r6 << 3
            int r12 = r12 + r11
            r13 = r2[r12]
            r12 = r3[r12]
            androidx.compose.ui.semantics.SemanticsNodeWithAdjustedBounds r12 = (androidx.compose.ui.semantics.SemanticsNodeWithAdjustedBounds) r12
            androidx.collection.MutableIntObjectMap r14 = r0.previousSemanticsNodes
            androidx.compose.ui.platform.SemanticsNodeCopy r15 = new androidx.compose.ui.platform.SemanticsNodeCopy
            androidx.compose.ui.semantics.SemanticsNode r12 = r12.getSemanticsNode()
            androidx.collection.IntObjectMap r5 = r0.getCurrentSemanticsNodes$ui()
            r15.<init>(r12, r5)
            r14.set(r13, r15)
        L57:
            long r7 = r7 >> r10
            int r11 = r11 + 1
            goto L31
        L5b:
            if (r9 != r10) goto L62
        L5d:
            if (r6 == r4) goto L62
            int r6 = r6 + 1
            goto L17
        L62:
            androidx.compose.ui.platform.SemanticsNodeCopy r1 = new androidx.compose.ui.platform.SemanticsNodeCopy
            androidx.compose.ui.platform.AndroidComposeView r2 = r0.view
            androidx.compose.ui.semantics.SemanticsOwner r2 = r2.getSemanticsOwner()
            androidx.compose.ui.semantics.SemanticsNode r2 = r2.getUnmergedRootSemanticsNode()
            androidx.collection.IntObjectMap r3 = r0.getCurrentSemanticsNodes$ui()
            r1.<init>(r2, r3)
            r0.previousSemanticsRoot = r1
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.contentcapture.AndroidContentCaptureManager.updateSemanticsCopy():void");
    }
}
