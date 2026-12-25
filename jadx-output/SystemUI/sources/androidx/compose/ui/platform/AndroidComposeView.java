package androidx.compose.ui.platform;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Canvas;
import android.graphics.Point;
import android.os.Handler;
import android.os.Looper;
import android.os.StrictMode;
import android.os.SystemClock;
import android.os.Trace;
import android.util.LongSparseArray;
import android.util.SparseArray;
import android.view.FocusFinder;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.ScrollCaptureTarget;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewStructure;
import android.view.ViewTreeObserver;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.animation.AnimationUtils;
import android.view.autofill.AutofillManager;
import android.view.autofill.AutofillValue;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.translation.ViewTranslationRequest;
import android.view.translation.ViewTranslationResponse;
import androidx.collection.IntObjectMapKt;
import androidx.collection.MutableIntObjectMap;
import androidx.collection.MutableObjectList;
import androidx.collection.MutableScatterSet;
import androidx.collection.ScatterMap;
import androidx.collection.ScatterSetKt;
import androidx.compose.runtime.MutableIntState;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotMutableIntStateImpl;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.collection.MutableVector;
import androidx.compose.runtime.retain.ForgetfulRetainedValuesStore;
import androidx.compose.runtime.retain.RetainedValuesStore;
import androidx.compose.runtime.snapshots.Snapshot;
import androidx.compose.runtime.snapshots.SnapshotKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.SessionMutex;
import androidx.compose.ui.autofill.AndroidAutofill;
import androidx.compose.ui.autofill.AndroidAutofill$$ExternalSyntheticOutline0;
import androidx.compose.ui.autofill.AndroidAutofillManager;
import androidx.compose.ui.autofill.AndroidAutofill_androidKt;
import androidx.compose.ui.autofill.Autofill;
import androidx.compose.ui.autofill.AutofillCallback;
import androidx.compose.ui.autofill.AutofillTree;
import androidx.compose.ui.autofill.PlatformAutofillManagerImpl;
import androidx.compose.ui.contentcapture.AndroidContentCaptureManager;
import androidx.compose.ui.draganddrop.AndroidDragAndDropManager;
import androidx.compose.ui.focus.BeyondBoundsLayoutKt$$ExternalSyntheticOutline0;
import androidx.compose.ui.focus.FocusDirection;
import androidx.compose.ui.focus.FocusInteropUtils_androidKt;
import androidx.compose.ui.focus.FocusListener;
import androidx.compose.ui.focus.FocusManager;
import androidx.compose.ui.focus.FocusOwner;
import androidx.compose.ui.focus.FocusOwnerImpl;
import androidx.compose.ui.focus.FocusOwnerImplKt;
import androidx.compose.ui.focus.FocusTargetModifierNode;
import androidx.compose.ui.focus.FocusTargetNode;
import androidx.compose.ui.focus.FocusTraversalKt;
import androidx.compose.ui.focus.PlatformFocusOwner;
import androidx.compose.ui.focus.TwoDimensionalFocusSearchKt;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.graphics.AndroidGraphicsContext_androidKt;
import androidx.compose.ui.graphics.CanvasHolder;
import androidx.compose.ui.graphics.GraphicsContext;
import androidx.compose.ui.graphics.Matrix;
import androidx.compose.ui.graphics.RectHelper_androidKt;
import androidx.compose.ui.graphics.layer.GraphicsLayer;
import androidx.compose.ui.hapticfeedback.HapticFeedback;
import androidx.compose.ui.input.InputMode;
import androidx.compose.ui.input.InputModeManager;
import androidx.compose.ui.input.InputModeManagerImpl;
import androidx.compose.ui.input.indirect.AndroidIndirectPointerEvent;
import androidx.compose.ui.input.indirect.AndroidIndirectPointerEvent_androidKt;
import androidx.compose.ui.input.indirect.IndirectPointerEvent;
import androidx.compose.ui.input.indirect.IndirectPointerEventPrimaryDirectionalMotionAxis;
import androidx.compose.ui.input.indirect.IndirectPointerInputModifierNode;
import androidx.compose.ui.input.key.KeyEventType;
import androidx.compose.ui.input.key.KeyEvent_androidKt;
import androidx.compose.ui.input.key.KeyInputModifierNode;
import androidx.compose.ui.input.pointer.MatrixPositionCalculator;
import androidx.compose.ui.input.pointer.MotionEventAdapter;
import androidx.compose.ui.input.pointer.PointerIcon;
import androidx.compose.ui.input.pointer.PointerIconService;
import androidx.compose.ui.input.pointer.PointerInputEvent;
import androidx.compose.ui.input.pointer.PointerInputEventData;
import androidx.compose.ui.input.pointer.PointerInputEventProcessor;
import androidx.compose.ui.input.rotary.RotaryInputModifierNode;
import androidx.compose.ui.input.rotary.RotaryScrollEvent;
import androidx.compose.ui.internal.InlineClassHelperKt;
import androidx.compose.ui.layout.InsetsListener;
import androidx.compose.ui.layout.IntrinsicMeasurable;
import androidx.compose.ui.layout.IntrinsicMeasureScope;
import androidx.compose.ui.layout.LayoutCoordinates;
import androidx.compose.ui.layout.LayoutCoordinatesKt;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.layout.PlaceableKt;
import androidx.compose.ui.layout.RectRulers;
import androidx.compose.ui.layout.RootMeasurePolicy;
import androidx.compose.ui.layout.RulerScope;
import androidx.compose.ui.layout.WindowInsetsRulerProvider;
import androidx.compose.ui.layout.WindowInsetsRulers_androidKt;
import androidx.compose.ui.modifier.ModifierLocalManager;
import androidx.compose.ui.node.DelegatableNodeKt;
import androidx.compose.ui.node.DelegatingNode;
import androidx.compose.ui.node.LayoutModifierNode;
import androidx.compose.ui.node.LayoutNode;
import androidx.compose.ui.node.LayoutNodeDrawScope;
import androidx.compose.ui.node.MeasureAndLayoutDelegate;
import androidx.compose.ui.node.NodeChain;
import androidx.compose.ui.node.OutOfFrameExecutor;
import androidx.compose.ui.node.OwnedLayer;
import androidx.compose.ui.node.Owner;
import androidx.compose.ui.node.OwnerSnapshotObserver;
import androidx.compose.ui.node.RootForTest;
import androidx.compose.ui.node.SemanticsModifierNode;
import androidx.compose.ui.node.TraversableNode;
import androidx.compose.ui.platform.AndroidComposeView;
import androidx.compose.ui.platform.LifecycleRetainedValuesStoreOwner;
import androidx.compose.ui.relocation.BringIntoViewModifierNode;
import androidx.compose.ui.scrollcapture.ScrollCapture;
import androidx.compose.ui.semantics.EmptySemanticsModifier;
import androidx.compose.ui.semantics.SemanticsOwner;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import androidx.compose.ui.spatial.ExecuteDelayed;
import androidx.compose.ui.spatial.RectManager;
import androidx.compose.ui.text.font.Font;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.input.PlatformTextInputService;
import androidx.compose.ui.text.input.TextInputService;
import androidx.compose.ui.text.input.TextInputServiceAndroid;
import androidx.compose.ui.text.intl.LocaleList;
import androidx.compose.ui.unit.AndroidDensity_androidKt;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.IntOffsetKt;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.compose.ui.viewinterop.AndroidViewHolder;
import androidx.core.os.LocaleListCompat;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.ViewCompat;
import androidx.lifecycle.DefaultLifecycleObserver;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.lifecycle.viewmodel.CreationExtras;
import androidx.media3.common.Timeline$$ExternalSyntheticBUOutline0;
import androidx.savedstate.SavedStateRegistryOwner;
import com.android.systemui.R;
import com.heytap.accessory.constant.AFConstants;
import java.lang.invoke.VarHandle;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.Consumer;
import kotlin.Deprecated;
import kotlin.Unit;
import kotlin.collections.ArrayDeque;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.TypeIntrinsics;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class AndroidComposeView extends ViewGroup implements Owner, PlatformFocusOwner, ViewRootForTest, MatrixPositionCalculator, DefaultLifecycleObserver, OutOfFrameExecutor, ViewTreeObserver.OnGlobalLayoutListener, ViewTreeObserver.OnScrollChangedListener, ViewTreeObserver.OnTouchModeChangeListener, FocusListener, ExecuteDelayed {
    private static Method addChangeCallbackMethod;
    private static Method dispatchOnScrollChangedMethod;
    private static Method getBooleanMethod;
    private static Runnable systemPropertiesChangedRunnable;
    private static Class<?> systemPropertiesClass;
    private AndroidViewsHandler _androidViewsHandler;
    private final AndroidAutofill _autofill;
    private final AndroidAutofillManager _autofillManager;
    private final MutableState _composeViewContext$delegate;
    private final InputModeManagerImpl _inputModeManager;
    private TextInputServiceAndroid _legacyTextInputServiceAndroid;
    private View _rootView;
    private SoftwareKeyboardController _softwareKeyboardController;
    private TextInputService _textInputService;
    private final MutableState _viewTreeOwners$delegate;
    private final LazyWindowInfo _windowInfo;
    private final AndroidAccessibilityManager accessibilityManager;
    private final AutofillTree autofillTree;
    private final CanvasHolder canvasHolder;
    private final AndroidClipboard clipboard;
    private final AndroidClipboardManager clipboardManager;
    private final AndroidComposeViewAccessibilityDelegateCompat composeAccessibilityDelegate;
    public boolean composeViewContextIncrementedDuringInit;
    private final MutableState configuration$delegate;
    private AndroidContentCaptureManager contentCaptureManager;
    private CoroutineContext coroutineContext;
    public float currentFrameRate;
    public float currentFrameRateCategory;
    private final MutableState density$delegate;
    private final State derivedIsAttached$delegate;
    private final MutableObjectList dirtyLayers;
    private final AndroidDragAndDropManager dragAndDropManager;
    private final MutableObjectList endApplyChangesListeners;
    private final FocusOwner focusOwner;
    private final MutableState fontFamilyResolver$delegate;
    private final Font.ResourceLoader fontLoader;
    public boolean forceUseMatrixCache;
    private LifecycleRetainedValuesStoreOwner.FrameEndScheduler frameEndScheduler;
    private View frameRateCategoryView;
    public long globalPosition;
    private final GraphicsContext graphicsContext;
    private final HapticFeedback hapticFeedBack;
    public boolean hoverExitReceived;
    private final IndirectPointerNavigationGestureDetector indirectPointerNavigationGestureDetector;
    private final InsetsListener insetsListener;
    private final MutableState isAttached$delegate;
    public boolean isDrawingContent;
    public boolean isPendingInteropViewLayoutChangeDispatch;
    public boolean keyboardModifiersRequireUpdate;
    public long lastDownPointerPosition;
    public long lastMatrixRecalculationAnimationTime;
    private final WeakCache layerCache;
    private final Function0 layoutChildViewsIfNeeded;
    private final MutableState layoutDirection$delegate;
    private final MutableIntObjectMap layoutNodes;
    private LifecycleRetainedValuesStoreOwner.RetainedValuesStoreEntry lifecycleRetainedValuesStoreOwnerEntry;
    private final State localeList$delegate;
    private final CalculateMatrixToWindow matrixToWindow;
    private final MeasureAndLayoutDelegate measureAndLayoutDelegate;
    private final ModifierLocalManager modifierLocalManager;
    private final MotionEventAdapter motionEventAdapter;
    public boolean observationClearRequested;
    private Constraints onMeasureConstraints;
    private Function1 onReadyForComposition;
    private final ArrayDeque outOfFrameQueue;
    private final Runnable outOfFrameRunnable;
    private final PointerIconService pointerIconService;
    private final PointerInputEventProcessor pointerInputEventProcessor;
    private MutableObjectList postponedDirtyLayers;
    private MotionEvent previousMotionEvent;
    private IndirectPointerEventPrimaryDirectionalMotionAxis primaryDirectionalMotionAxisOverride;
    public boolean processingRequestFocusForNextNonChildView;
    private final RectManager rectManager;
    public long relayoutTime;
    private final Function0 resendMotionEventOnLayout;
    private final AndroidComposeView$resendMotionEventRunnable$1 resendMotionEventRunnable;
    private RetainedValuesStore retainedValuesStore;
    private final LayoutNode root;
    private final ScrollCapture scrollCapture;
    private final SemanticsOwner semanticsOwner;
    private final Runnable sendHoverExitEvent;
    private final LayoutNodeDrawScope sharedDrawScope;
    private final OwnerSnapshotObserver snapshotObserver;
    public final boolean superclassInitComplete;
    private final AtomicReference<SessionMutex.Session> textInputSessionMutex;
    private final TextToolbar textToolbar;
    private final float[] tmpMatrix;
    private final int[] tmpPositionArray;
    private RootForTest.UncaughtExceptionHandler uncaughtExceptionHandler;
    private final ViewConfiguration viewConfiguration;
    private DrawChildContainer viewLayersContainer;
    private final float[] viewToWindowMatrix;
    private final State viewTreeOwners$delegate;
    public boolean wasMeasuredWithMultipleConstraints;
    public long windowPosition;
    private final float[] windowToViewMatrix;
    public static final Companion Companion = new Companion();
    private static final MutableObjectList composeViews = new MutableObjectList();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public final class Companion {
        private final boolean getIsShowingLayoutBounds() {
            try {
                if (AndroidComposeView.systemPropertiesClass == null) {
                    AndroidComposeView.systemPropertiesClass = Class.forName("android.os.SystemProperties");
                }
                if (AndroidComposeView.getBooleanMethod == null) {
                    Class cls = AndroidComposeView.systemPropertiesClass;
                    AndroidComposeView.getBooleanMethod = cls != null ? cls.getDeclaredMethod("getBoolean", String.class, Boolean.TYPE) : null;
                }
                Method method = AndroidComposeView.getBooleanMethod;
                Object objInvoke = method != null ? method.invoke(null, "debug.layout", Boolean.FALSE) : null;
                return Intrinsics.areEqual(objInvoke instanceof Boolean ? (Boolean) objInvoke : null, Boolean.TRUE);
            } catch (Exception unused) {
                return false;
            }
        }

        @SuppressLint({"BanUncheckedReflection"})
        public final void dispatchOnScrollChanged(ViewTreeObserver viewTreeObserver) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
            try {
                if (AndroidComposeView.dispatchOnScrollChangedMethod == null) {
                    Class[] clsArr = new Class[0];
                    Method declaredMethod = viewTreeObserver.getClass().getDeclaredMethod("dispatchOnScrollChanged", null);
                    declaredMethod.setAccessible(true);
                    AndroidComposeView.dispatchOnScrollChangedMethod = declaredMethod;
                }
                Method method = AndroidComposeView.dispatchOnScrollChangedMethod;
                if (method != null) {
                    method.invoke(viewTreeObserver, null);
                }
            } catch (Exception unused) {
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes.dex */
    public final class RootModifierNode extends Modifier.Node implements BringIntoViewModifierNode, SemanticsModifierNode, RotaryInputModifierNode, KeyInputModifierNode, LayoutModifierNode, TraversableNode, WindowInsetsRulerProvider {
        public int previousGeneration = -1;
        private final Function1 rulerLambda = new Function1() { // from class: androidx.compose.ui.platform.AndroidComposeView$RootModifierNode$rulerLambda$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                RulerScope rulerScope = (RulerScope) obj;
                AndroidComposeView.RootModifierNode rootModifierNode = this.this$0;
                rootModifierNode.setPreviousGeneration(((SnapshotMutableIntStateImpl) rootModifierNode.getGeneration()).getIntValue());
                if (this.this$0.getPreviousGeneration() > 0 && ComposeView_androidKt.getAreWindowInsetsRulersEnabled()) {
                    WindowInsetsRulers_androidKt.provideWindowInsetsRulers(rulerScope, this.this$0);
                }
                return Unit.INSTANCE;
            }
        };

        public RootModifierNode() {
        }

        public static /* synthetic */ void getRulerLambda$annotations() {
        }

        @Override // androidx.compose.ui.node.SemanticsModifierNode
        public void applySemantics(SemanticsPropertyReceiver semanticsPropertyReceiver) {
        }

        @Override // androidx.compose.ui.relocation.BringIntoViewModifierNode
        public Object bringIntoView(LayoutCoordinates layoutCoordinates, Function0 function0, Continuation continuation) {
            long jPositionInRoot = LayoutCoordinatesKt.positionInRoot(layoutCoordinates);
            Rect rect = (Rect) function0.invoke();
            Rect rectM2858translatek4lQ0M = rect != null ? rect.m2858translatek4lQ0M(jPositionInRoot) : null;
            if (rectM2858translatek4lQ0M != null) {
                AndroidComposeView.this.requestRectangleOnScreen(RectHelper_androidKt.toAndroidRect(rectM2858translatek4lQ0M), false);
            }
            return Unit.INSTANCE;
        }

        @Override // androidx.compose.ui.layout.WindowInsetsRulerProvider
        public MutableObjectList getCutoutRects() {
            return getInsetsListener().getDisplayCutouts();
        }

        @Override // androidx.compose.ui.layout.WindowInsetsRulerProvider
        public List<RectRulers> getCutoutRulers() {
            return getInsetsListener().getDisplayCutoutRulers();
        }

        public final MutableIntState getGeneration() {
            return getInsetsListener().getGeneration();
        }

        @Override // androidx.compose.ui.layout.WindowInsetsRulerProvider
        public InsetsListener getInsetsListener() {
            return AndroidComposeView.this.getInsetsListener();
        }

        @Override // androidx.compose.ui.layout.WindowInsetsRulerProvider
        public ScatterMap getInsetsValues() {
            return getInsetsListener().getInsetsValues();
        }

        public final int getPreviousGeneration() {
            return this.previousGeneration;
        }

        public final Function1 getRulerLambda() {
            return this.rulerLambda;
        }

        @Override // androidx.compose.ui.node.SemanticsModifierNode
        public /* bridge */ /* synthetic */ boolean getShouldClearDescendantSemantics() {
            return super.getShouldClearDescendantSemantics();
        }

        @Override // androidx.compose.ui.node.SemanticsModifierNode
        public /* bridge */ /* synthetic */ boolean getShouldMergeDescendantSemantics() {
            return super.getShouldMergeDescendantSemantics();
        }

        @Override // androidx.compose.ui.node.TraversableNode
        public Object getTraverseKey() {
            return WindowInsetsRulers_androidKt.RulerKey;
        }

        @Override // androidx.compose.ui.node.LayoutModifierNode
        public /* bridge */ /* synthetic */ int maxIntrinsicHeight(IntrinsicMeasureScope intrinsicMeasureScope, IntrinsicMeasurable intrinsicMeasurable, int i) {
            return super.maxIntrinsicHeight(intrinsicMeasureScope, intrinsicMeasurable, i);
        }

        @Override // androidx.compose.ui.node.LayoutModifierNode
        public /* bridge */ /* synthetic */ int maxIntrinsicWidth(IntrinsicMeasureScope intrinsicMeasureScope, IntrinsicMeasurable intrinsicMeasurable, int i) {
            return super.maxIntrinsicWidth(intrinsicMeasureScope, intrinsicMeasurable, i);
        }

        @Override // androidx.compose.ui.node.LayoutModifierNode
        /* renamed from: measure-3p2s80s */
        public MeasureResult mo50measure3p2s80s(MeasureScope measureScope, Measurable measurable, long j) {
            final Placeable placeableMo3825measureBRTryo0 = measurable.mo3825measureBRTryo0(j);
            return MeasureScope.layout$default(measureScope, placeableMo3825measureBRTryo0.getWidth(), placeableMo3825measureBRTryo0.getHeight(), null, this.rulerLambda, new Function1() { // from class: androidx.compose.ui.platform.AndroidComposeView$RootModifierNode$measure$1
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    ((Placeable.PlacementScope) obj).place(placeableMo3825measureBRTryo0, 0, 0, 0.0f);
                    return Unit.INSTANCE;
                }
            }, 4, null);
        }

        @Override // androidx.compose.ui.node.LayoutModifierNode
        public /* bridge */ /* synthetic */ int minIntrinsicHeight(IntrinsicMeasureScope intrinsicMeasureScope, IntrinsicMeasurable intrinsicMeasurable, int i) {
            return super.minIntrinsicHeight(intrinsicMeasureScope, intrinsicMeasurable, i);
        }

        @Override // androidx.compose.ui.node.LayoutModifierNode
        public /* bridge */ /* synthetic */ int minIntrinsicWidth(IntrinsicMeasureScope intrinsicMeasureScope, IntrinsicMeasurable intrinsicMeasurable, int i) {
            return super.minIntrinsicWidth(intrinsicMeasureScope, intrinsicMeasurable, i);
        }

        @Override // androidx.compose.ui.input.key.KeyInputModifierNode
        /* renamed from: onKeyEvent-ZmokQxo */
        public boolean mo118onKeyEventZmokQxo(KeyEvent keyEvent) {
            final FocusDirection focusDirectionM2768toFocusDirectionZmokQxo = FocusInteropUtils_androidKt.m2768toFocusDirectionZmokQxo(keyEvent);
            if (focusDirectionM2768toFocusDirectionZmokQxo == null) {
                return false;
            }
            int i = focusDirectionM2768toFocusDirectionZmokQxo.value;
            if (KeyEvent_androidKt.m3710getTypeZmokQxo(keyEvent) != KeyEventType.Companion.m3706getKeyDownCS__XNY()) {
                return false;
            }
            AndroidComposeView androidComposeView = AndroidComposeView.this;
            FocusTargetNode activeFocusTargetNode = androidComposeView.getFocusOwner().getActiveFocusTargetNode();
            if (activeFocusTargetNode == null || !activeFocusTargetNode.isInteropViewHost || !androidComposeView.m4017moveFocusInChildren3ESFkO8(i)) {
                Boolean boolMo2772focusSearchULY8qGw = androidComposeView.getFocusOwner().mo2772focusSearchULY8qGw(i, androidComposeView.getEmbeddedViewFocusRect(), new Function1() { // from class: androidx.compose.ui.platform.AndroidComposeView$RootModifierNode$onKeyEvent$focusWasMovedOrCancelled$1
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return Boolean.valueOf(((FocusTargetNode) obj).m2787requestFocus3ESFkO8(focusDirectionM2768toFocusDirectionZmokQxo.value));
                    }
                });
                if (!(boolMo2772focusSearchULY8qGw != null ? boolMo2772focusSearchULY8qGw.booleanValue() : true)) {
                    if (!FocusOwnerImplKt.m2778is1dFocusSearch3ESFkO8(i)) {
                        return false;
                    }
                    Integer numM2767toAndroidFocusDirection3ESFkO8 = FocusInteropUtils_androidKt.m2767toAndroidFocusDirection3ESFkO8(i);
                    View viewFindNextFocus = FocusFinder.getInstance().findNextFocus((ViewGroup) androidComposeView.getRootView(), androidComposeView.getView(), numM2767toAndroidFocusDirection3ESFkO8 != null ? numM2767toAndroidFocusDirection3ESFkO8.intValue() : 2);
                    if (viewFindNextFocus == null || viewFindNextFocus.equals(androidComposeView)) {
                        return ((FocusOwnerImpl) androidComposeView.getFocusOwner()).m2777resetFocus3ESFkO8(i);
                    }
                    return false;
                }
            }
            return true;
        }

        @Override // androidx.compose.ui.input.key.KeyInputModifierNode
        /* renamed from: onPreKeyEvent-ZmokQxo */
        public boolean mo120onPreKeyEventZmokQxo(KeyEvent keyEvent) {
            return false;
        }

        @Override // androidx.compose.ui.input.rotary.RotaryInputModifierNode
        public boolean onPreRotaryScrollEvent(RotaryScrollEvent rotaryScrollEvent) {
            return false;
        }

        @Override // androidx.compose.ui.input.rotary.RotaryInputModifierNode
        public boolean onRotaryScrollEvent(RotaryScrollEvent rotaryScrollEvent) {
            return false;
        }

        public final void setPreviousGeneration(int i) {
            this.previousGeneration = i;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes5.dex */
    public final class ViewTreeOwners {
        private final LifecycleOwner lifecycleOwner;
        private final SavedStateRegistryOwner savedStateRegistryOwner;
        private final ViewModelStoreOwner viewModelStoreOwner;

        public ViewTreeOwners(LifecycleOwner lifecycleOwner, SavedStateRegistryOwner savedStateRegistryOwner, ViewModelStoreOwner viewModelStoreOwner) {
            this.lifecycleOwner = lifecycleOwner;
            this.savedStateRegistryOwner = savedStateRegistryOwner;
            this.viewModelStoreOwner = viewModelStoreOwner;
        }

        public final LifecycleOwner getLifecycleOwner() {
            return this.lifecycleOwner;
        }

        public final SavedStateRegistryOwner getSavedStateRegistryOwner() {
            return this.savedStateRegistryOwner;
        }

        public final ViewModelStoreOwner getViewModelStoreOwner() {
            return this.viewModelStoreOwner;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: androidx.compose.ui.platform.AndroidComposeView$textInputSession$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes5.dex */
    final class C11071 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public C11071(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AndroidComposeView.this.textInputSession(null, this);
        }
    }

    /* renamed from: $r8$lambda$TCv4mWygRVUo-fdfoGfRKe-TcqM, reason: not valid java name */
    public static void m4008$r8$lambda$TCv4mWygRVUofdfoGfRKeTcqM(AndroidComposeView androidComposeView) {
        Trace.beginSection("AndroidOwner:outOfFrameExecutor");
        while (!androidComposeView.outOfFrameQueue.isEmpty()) {
            try {
                ((Function0) androidComposeView.outOfFrameQueue.removeLast()).invoke();
            } finally {
                Trace.endSection();
            }
        }
    }

    /* renamed from: $r8$lambda$siqLHOlI886CP2D-W48WrqJJzyI, reason: not valid java name */
    public static void m4009$r8$lambda$siqLHOlI886CP2DW48WrqJJzyI(AndroidComposeView androidComposeView) {
        androidComposeView.hoverExitReceived = false;
        MotionEvent motionEvent = androidComposeView.previousMotionEvent;
        motionEvent.getClass();
        if (motionEvent.getActionMasked() == 10) {
            androidComposeView.m4019sendMotionEvent8iAsVTc(motionEvent);
        } else {
            Path$$ExternalSyntheticBUOutline0.m$1("The ACTION_HOVER_EXIT event was not cleared.");
        }
    }

    public AndroidComposeView(Context context, ComposeViewContext composeViewContext) {
        super(context);
        this._composeViewContext$delegate = SnapshotStateKt.mutableStateOf(composeViewContext, SnapshotStateKt.structuralEqualityPolicy());
        Offset.Companion companion = Offset.Companion;
        this.lastDownPointerPosition = companion.m2842getUnspecifiedF1C5BW0();
        int i = 1;
        this.superclassInitComplete = true;
        this.sharedDrawScope = composeViewContext.getSharedDrawScope$ui();
        this.retainedValuesStore = ForgetfulRetainedValuesStore.INSTANCE;
        this.outOfFrameQueue = new ArrayDeque();
        AndroidComposeView$$ExternalSyntheticLambda0 androidComposeView$$ExternalSyntheticLambda0 = new AndroidComposeView$$ExternalSyntheticLambda0(0);
        androidComposeView$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.outOfFrameRunnable = androidComposeView$$ExternalSyntheticLambda0;
        this.density$delegate = SnapshotStateKt.mutableStateOf(AndroidDensity_androidKt.Density(context), SnapshotStateKt.referentialEqualityPolicy());
        this.focusOwner = new FocusOwnerImpl(this, this);
        this.coroutineContext = composeViewContext.getCompositionContext$ui().getEffectCoroutineContext();
        this.dragAndDropManager = new AndroidDragAndDropManager(new AndroidComposeView$dragAndDropManager$1(3, this, AndroidComposeView.class, "startDrag", "startDrag-12SF9DM(Landroidx/compose/ui/draganddrop/DragAndDropTransferData;JLkotlin/jvm/functions/Function1;)Z", 0));
        this._windowInfo = new LazyWindowInfo();
        this.isAttached$delegate = SnapshotStateKt.mutableStateOf(Boolean.FALSE, SnapshotStateKt.structuralEqualityPolicy());
        this.derivedIsAttached$delegate = SnapshotStateKt.derivedStateOf(new Function0() { // from class: androidx.compose.ui.platform.AndroidComposeView$derivedIsAttached$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(((Boolean) this.this$0.isAttached$delegate.getValue()).booleanValue());
            }
        });
        this.canvasHolder = composeViewContext.getCanvasHolder$ui();
        this.viewConfiguration = composeViewContext.getViewConfiguration$ui();
        this.insetsListener = new InsetsListener(this);
        LayoutNode layoutNode = new LayoutNode(3);
        layoutNode.setMeasurePolicy(RootMeasurePolicy.INSTANCE);
        layoutNode.setDensity(getDensity());
        layoutNode.setViewConfiguration(getViewConfiguration());
        AndroidComposeView$root$1$1 androidComposeView$root$1$1 = new AndroidComposeView$root$1$1();
        androidComposeView$root$1$1.this$0 = this;
        VarHandle.storeStoreFence();
        layoutNode.setModifier(androidComposeView$root$1$1.then(getFocusOwner().getModifier()).then(getDragAndDropManager().getModifier()));
        this.root = layoutNode;
        this.layoutNodes = IntObjectMapKt.mutableIntObjectMapOf();
        this.rectManager = new RectManager(getLayoutNodes(), this);
        this.semanticsOwner = new SemanticsOwner(getRoot(), new EmptySemanticsModifier(), getLayoutNodes());
        AndroidComposeViewAccessibilityDelegateCompat androidComposeViewAccessibilityDelegateCompat = new AndroidComposeViewAccessibilityDelegateCompat(this);
        this.composeAccessibilityDelegate = androidComposeViewAccessibilityDelegateCompat;
        this.contentCaptureManager = new AndroidContentCaptureManager(this, new AndroidComposeView$contentCaptureManager$1(0, this, AndroidComposeView_androidKt.class, "getContentCaptureSessionCompat", "getContentCaptureSessionCompat(Landroid/view/View;)Landroidx/compose/ui/contentcapture/ContentCaptureSessionWrapper;", 1));
        this.accessibilityManager = composeViewContext.getAccessibilityManager$ui();
        this.graphicsContext = AndroidGraphicsContext_androidKt.GraphicsContext(this);
        this.autofillTree = new AutofillTree();
        this.dirtyLayers = new MutableObjectList();
        this.motionEventAdapter = new MotionEventAdapter();
        this.pointerInputEventProcessor = new PointerInputEventProcessor(getRoot());
        this.configuration$delegate = SnapshotStateKt.mutableStateOf(new Configuration(context.getResources().getConfiguration()), SnapshotStateKt.structuralEqualityPolicy());
        this.localeList$delegate = SnapshotStateKt.derivedStateOf(new Function0() { // from class: androidx.compose.ui.platform.AndroidComposeView$localeList$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                LocaleListCompat localeListCompatWrap = LocaleListCompat.wrap(this.this$0.getConfiguration().getLocales());
                if (localeListCompatWrap.mImpl.mLocaleList.isEmpty()) {
                    localeListCompatWrap = LocaleListCompat.getDefault();
                }
                int size = localeListCompatWrap.mImpl.mLocaleList.size();
                ArrayList arrayList = new ArrayList(size);
                for (int i2 = 0; i2 < size; i2++) {
                    Locale locale = localeListCompatWrap.mImpl.mLocaleList.get(i2);
                    locale.getClass();
                    arrayList.add(new androidx.compose.ui.text.intl.Locale(locale));
                }
                return new LocaleList(arrayList);
            }
        });
        this._autofill = new AndroidAutofill(this, getAutofillTree());
        AutofillManager autofillManager = (AutofillManager) context.getSystemService(AutofillManager.class);
        if (autofillManager == null) {
            throw AndroidAutofill$$ExternalSyntheticOutline0.m("Autofill service could not be located.");
        }
        this._autofillManager = new AndroidAutofillManager(new PlatformAutofillManagerImpl(autofillManager), getSemanticsOwner(), this, getRectManager(), context.getPackageName());
        this.clipboardManager = composeViewContext.getClipboardManager$ui();
        this.clipboard = composeViewContext.getClipboard$ui();
        this.snapshotObserver = new OwnerSnapshotObserver(new Function1() { // from class: androidx.compose.ui.platform.AndroidComposeView$snapshotObserver$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Function0 function0 = (Function0) obj;
                this.this$0.getUncaughtExceptionHandler$ui();
                Handler handler = this.this$0.getHandler();
                if ((handler != null ? handler.getLooper() : null) == Looper.myLooper()) {
                    function0.invoke();
                } else {
                    Handler handler2 = this.this$0.getHandler();
                    if (handler2 != null) {
                        AndroidComposeView$$ExternalSyntheticLambda2 androidComposeView$$ExternalSyntheticLambda2 = new AndroidComposeView$$ExternalSyntheticLambda2(1);
                        androidComposeView$$ExternalSyntheticLambda2.f$0 = function0;
                        VarHandle.storeStoreFence();
                        handler2.post(androidComposeView$$ExternalSyntheticLambda2);
                    }
                }
                return Unit.INSTANCE;
            }
        });
        this.measureAndLayoutDelegate = new MeasureAndLayoutDelegate(getRoot());
        this.globalPosition = 9223372034707292159L;
        this.tmpPositionArray = new int[]{0, 0};
        this.tmpMatrix = Matrix.m3091constructorimpl(new float[]{1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f});
        this.viewToWindowMatrix = Matrix.m3091constructorimpl(new float[]{1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f});
        this.windowToViewMatrix = Matrix.m3091constructorimpl(new float[]{1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f});
        this.lastMatrixRecalculationAnimationTime = -1L;
        this.windowPosition = companion.m2841getInfiniteF1C5BW0();
        this._viewTreeOwners$delegate = SnapshotStateKt.mutableStateOf(null, SnapshotStateKt.structuralEqualityPolicy());
        this.viewTreeOwners$delegate = SnapshotStateKt.derivedStateOf(new Function0() { // from class: androidx.compose.ui.platform.AndroidComposeView$viewTreeOwners$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return this.this$0.get_viewTreeOwners();
            }
        });
        this.textInputSessionMutex = SessionMutex.m2719constructorimpl();
        this.fontLoader = composeViewContext.getFontLoader$ui();
        this.fontFamilyResolver$delegate = composeViewContext.getFontFamilyResolver$ui();
        LayoutDirection layoutDirection = FocusInteropUtils_androidKt.toLayoutDirection(context.getResources().getConfiguration().getLayoutDirection());
        this.layoutDirection$delegate = SnapshotStateKt.mutableStateOf(layoutDirection == null ? LayoutDirection.Ltr : layoutDirection, SnapshotStateKt.structuralEqualityPolicy());
        this.hapticFeedBack = composeViewContext.getHapticFeedback$ui();
        this._inputModeManager = new InputModeManagerImpl(isInTouchMode() ? InputMode.Companion.m3381getTouchaOaMEAU() : InputMode.Companion.m3380getKeyboardaOaMEAU(), new AndroidComposeView$_inputModeManager$1());
        this.modifierLocalManager = new ModifierLocalManager(this);
        this.textToolbar = new AndroidTextToolbar(this);
        this.layerCache = new WeakCache();
        this.endApplyChangesListeners = new MutableObjectList();
        AndroidComposeView$resendMotionEventRunnable$1 androidComposeView$resendMotionEventRunnable$1 = new AndroidComposeView$resendMotionEventRunnable$1();
        androidComposeView$resendMotionEventRunnable$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.resendMotionEventRunnable = androidComposeView$resendMotionEventRunnable$1;
        AndroidComposeView$$ExternalSyntheticLambda0 androidComposeView$$ExternalSyntheticLambda02 = new AndroidComposeView$$ExternalSyntheticLambda0(i);
        androidComposeView$$ExternalSyntheticLambda02.f$0 = this;
        VarHandle.storeStoreFence();
        this.sendHoverExitEvent = androidComposeView$$ExternalSyntheticLambda02;
        this.indirectPointerNavigationGestureDetector = new IndirectPointerNavigationGestureDetector(context, new Function1() { // from class: androidx.compose.ui.platform.AndroidComposeView$indirectPointerNavigationGestureDetector$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                ((FocusOwnerImpl) this.this$0.getFocusOwner()).m2776moveFocusaToIllA(((FocusDirection) obj).value, false);
                return Unit.INSTANCE;
            }
        });
        this.resendMotionEventOnLayout = new Function0() { // from class: androidx.compose.ui.platform.AndroidComposeView$resendMotionEventOnLayout$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                MotionEvent motionEvent = this.this$0.previousMotionEvent;
                if (motionEvent != null) {
                    boolean zContains = CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{9, 7, 8}).contains(Integer.valueOf(motionEvent.getActionMasked()));
                    MotionEvent motionEvent2 = this.this$0.previousMotionEvent;
                    boolean z = false;
                    if (motionEvent2 != null && motionEvent2.getButtonState() == 0) {
                        z = true;
                    }
                    if (zContains && z) {
                        this.this$0.relayoutTime = SystemClock.uptimeMillis();
                        AndroidComposeView androidComposeView = this.this$0;
                        androidComposeView.post(androidComposeView.resendMotionEventRunnable);
                    }
                }
                this.this$0.layoutChildViewsIfNeeded.invoke();
                return Unit.INSTANCE;
            }
        };
        this.layoutChildViewsIfNeeded = new Function0() { // from class: androidx.compose.ui.platform.AndroidComposeView$layoutChildViewsIfNeeded$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                AndroidViewsHandler androidViewsHandler = this.this$0._androidViewsHandler;
                if (androidViewsHandler != null) {
                    int childCount = androidViewsHandler.getChildCount();
                    for (int i2 = 0; i2 < childCount; i2++) {
                        View childAt = androidViewsHandler.getChildAt(i2);
                        AndroidViewHolder androidViewHolder = childAt instanceof AndroidViewHolder ? (AndroidViewHolder) childAt : null;
                        if (androidViewHolder != null && androidViewHolder.isLayoutRequested()) {
                            androidViewHolder.layout(androidViewHolder.getLeft(), androidViewHolder.getTop(), androidViewHolder.getRight(), androidViewHolder.getBottom());
                        }
                    }
                }
                return Unit.INSTANCE;
            }
        };
        this.matrixToWindow = new CalculateMatrixToWindowApi29();
        addOnAttachStateChangeListener(this.contentCaptureManager);
        setWillNotDraw(false);
        setFocusable(true);
        AndroidComposeViewVerificationHelperMethodsO.INSTANCE.focusable(this, 1, false);
        setFocusableInTouchMode(true);
        setClipChildren(false);
        ViewCompat.setAccessibilityDelegate(this, androidComposeViewAccessibilityDelegateCompat);
        Function1 onViewCreatedCallback = ViewRootForTest.Companion.getOnViewCreatedCallback();
        if (onViewCreatedCallback != null) {
            onViewCreatedCallback.invoke(this);
        }
        setOnDragListener(getDragAndDropManager());
        getRoot().attach$ui(this);
        AndroidComposeViewForceDarkModeQ.INSTANCE.disallowForceDark(this);
        View view = new View(context);
        view.setLayoutParams(new ViewGroup.LayoutParams(1, 1));
        view.setTag(R.id.hide_in_inspector_tag, Boolean.TRUE);
        this.frameRateCategoryView = view;
        addView(view);
        this.scrollCapture = new ScrollCapture();
        AndroidComposeView$pointerIconService$1 androidComposeView$pointerIconService$1 = new AndroidComposeView$pointerIconService$1();
        androidComposeView$pointerIconService$1.this$0 = this;
        androidComposeView$pointerIconService$1.currentMouseCursorIcon = PointerIcon.Companion.getDefault();
        VarHandle.storeStoreFence();
        this.pointerIconService = androidComposeView$pointerIconService$1;
    }

    public static final void access$addExtraDataToAccessibilityNodeInfoHelper(AndroidComposeView androidComposeView, int i, AccessibilityNodeInfo accessibilityNodeInfo, String str) {
        int orDefault;
        boolean zAreEqual = Intrinsics.areEqual(str, androidComposeView.composeAccessibilityDelegate.getExtraDataTestTraversalBeforeVal$ui());
        AndroidComposeViewAccessibilityDelegateCompat androidComposeViewAccessibilityDelegateCompat = androidComposeView.composeAccessibilityDelegate;
        if (zAreEqual) {
            int orDefault2 = androidComposeViewAccessibilityDelegateCompat.getIdToBeforeMap$ui().getOrDefault(i);
            if (orDefault2 != -1) {
                accessibilityNodeInfo.getExtras().putInt(str, orDefault2);
                return;
            }
            return;
        }
        if (!Intrinsics.areEqual(str, androidComposeViewAccessibilityDelegateCompat.getExtraDataTestTraversalAfterVal$ui()) || (orDefault = androidComposeView.composeAccessibilityDelegate.getIdToAfterMap$ui().getOrDefault(i)) == -1) {
            return;
        }
        accessibilityNodeInfo.getExtras().putInt(str, orDefault);
    }

    public static void clearChildInvalidObservations(ViewGroup viewGroup) {
        int childCount = viewGroup.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = viewGroup.getChildAt(i);
            if (childAt instanceof AndroidComposeView) {
                ((AndroidComposeView) childAt).onEndApplyChanges();
            } else if (childAt instanceof ViewGroup) {
                clearChildInvalidObservations((ViewGroup) childAt);
            }
        }
    }

    /* renamed from: convertMeasureSpec-I7RO_PI, reason: not valid java name */
    public static long m4010convertMeasureSpecI7RO_PI(int i) {
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        if (mode == Integer.MIN_VALUE) {
            return size;
        }
        if (mode == 0) {
            return 2147483647L;
        }
        if (mode == 1073741824) {
            long j = size;
            return j | (j << 32);
        }
        Timeline$$ExternalSyntheticBUOutline0.m();
        return 0L;
    }

    private final boolean getDerivedIsAttached() {
        return ((Boolean) this.derivedIsAttached$delegate.getValue()).booleanValue();
    }

    @Deprecated
    public static /* synthetic */ void getFontLoader$annotations() {
    }

    public static /* synthetic */ void getLastMatrixRecalculationAnimationTime$ui$annotations() {
    }

    private final TextInputServiceAndroid getLegacyTextInputServiceAndroid() {
        TextInputServiceAndroid textInputServiceAndroid = this._legacyTextInputServiceAndroid;
        if (textInputServiceAndroid != null) {
            return textInputServiceAndroid;
        }
        TextInputServiceAndroid textInputServiceAndroid2 = new TextInputServiceAndroid(getView(), this);
        this._legacyTextInputServiceAndroid = textInputServiceAndroid2;
        return textInputServiceAndroid2;
    }

    /* renamed from: getPrimaryDirectionalMotionAxisOverride-dqNNBbU$ui$annotations, reason: not valid java name */
    public static /* synthetic */ void m4011getPrimaryDirectionalMotionAxisOverridedqNNBbU$ui$annotations() {
    }

    public static /* synthetic */ void getRoot$annotations() {
    }

    public static /* synthetic */ void getShowLayoutBounds$annotations() {
    }

    @Deprecated
    public static /* synthetic */ void getTextInputService$annotations() {
    }

    public static /* synthetic */ void getWindowInfo$annotations() {
    }

    private final ComposeViewContext get_composeViewContext() {
        return (ComposeViewContext) this._composeViewContext$delegate.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ViewTreeOwners get_viewTreeOwners() {
        return (ViewTreeOwners) this._viewTreeOwners$delegate.getValue();
    }

    public static void invalidateLayers(LayoutNode layoutNode) {
        layoutNode.invalidateLayers$ui();
        MutableVector mutableVector = layoutNode.get_children$ui();
        Object[] objArr = mutableVector.content;
        int size = mutableVector.getSize();
        for (int i = 0; i < size; i++) {
            invalidateLayers((LayoutNode) objArr[i]);
        }
    }

    public static boolean isBadMotionEvent(MotionEvent motionEvent) {
        boolean z = (Float.floatToRawIntBits(motionEvent.getX()) & Integer.MAX_VALUE) >= 2139095040 || (Float.floatToRawIntBits(motionEvent.getY()) & Integer.MAX_VALUE) >= 2139095040 || (Float.floatToRawIntBits(motionEvent.getRawX()) & Integer.MAX_VALUE) >= 2139095040 || (Float.floatToRawIntBits(motionEvent.getRawY()) & Integer.MAX_VALUE) >= 2139095040;
        if (!z) {
            int pointerCount = motionEvent.getPointerCount();
            for (int i = 1; i < pointerCount; i++) {
                z = (Float.floatToRawIntBits(motionEvent.getX(i)) & Integer.MAX_VALUE) >= 2139095040 || (Float.floatToRawIntBits(motionEvent.getY(i)) & Integer.MAX_VALUE) >= 2139095040 || !MotionEventVerifierApi29.INSTANCE.isValidMotionEvent(motionEvent, i);
                if (z) {
                    break;
                }
            }
        }
        return z;
    }

    private final void setAttached(boolean z) {
        this.isAttached$delegate.setValue(Boolean.valueOf(z));
    }

    private void setDensity(Density density) {
        this.density$delegate.setValue(density);
    }

    private void setFontFamilyResolver(FontFamily.Resolver resolver) {
        this.fontFamilyResolver$delegate.setValue(resolver);
    }

    private void setLayoutDirection(LayoutDirection layoutDirection) {
        this.layoutDirection$delegate.setValue(layoutDirection);
    }

    private final void set_composeViewContext(ComposeViewContext composeViewContext) {
        this._composeViewContext$delegate.setValue(composeViewContext);
    }

    private final void set_viewTreeOwners(ViewTreeOwners viewTreeOwners) {
        this._viewTreeOwners$delegate.setValue(viewTreeOwners);
    }

    public final void addAndroidView(AndroidViewHolder androidViewHolder, final LayoutNode layoutNode) {
        getAndroidViewsHandler$ui().getHolderToLayoutNode().put(androidViewHolder, layoutNode);
        getAndroidViewsHandler$ui().addView(androidViewHolder);
        getAndroidViewsHandler$ui().getLayoutNodeToHolder().put(layoutNode, androidViewHolder);
        androidViewHolder.setImportantForAccessibility(1);
        ViewCompat.setAccessibilityDelegate(androidViewHolder, new AccessibilityDelegateCompat() { // from class: androidx.compose.ui.platform.AndroidComposeView.addAndroidView.1
            /* JADX WARN: Removed duplicated region for block: B:19:0x004e  */
            @Override // androidx.core.view.AccessibilityDelegateCompat
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void onInitializeAccessibilityNodeInfo(android.view.View r6, androidx.core.view.accessibility.AccessibilityNodeInfoCompat r7) {
                /*
                    r5 = this;
                    super.onInitializeAccessibilityNodeInfo(r6, r7)
                    androidx.compose.ui.platform.AndroidComposeView r6 = androidx.compose.ui.platform.AndroidComposeView.this
                    androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat r0 = androidx.compose.ui.platform.AndroidComposeView.access$getComposeAccessibilityDelegate$p(r6)
                    boolean r0 = r0.isEnabled$ui()
                    if (r0 == 0) goto L13
                    r0 = 0
                    r7.setVisibleToUser(r0)
                L13:
                    androidx.compose.ui.node.LayoutNode r0 = r2
                    androidx.compose.ui.node.LayoutNode r1 = r0.getParent$ui()
                L19:
                    r2 = 0
                    if (r1 == 0) goto L2e
                    androidx.compose.ui.node.NodeChain r3 = r1.getNodes$ui()
                    r4 = 8
                    boolean r3 = r3.m3964hasH91voCI$ui(r4)
                    if (r3 == 0) goto L29
                    goto L2f
                L29:
                    androidx.compose.ui.node.LayoutNode r1 = r1.getParent$ui()
                    goto L19
                L2e:
                    r1 = r2
                L2f:
                    if (r1 == 0) goto L39
                    int r1 = r1.getSemanticsId()
                    java.lang.Integer r2 = java.lang.Integer.valueOf(r1)
                L39:
                    r1 = -1
                    if (r2 == 0) goto L4e
                    androidx.compose.ui.semantics.SemanticsOwner r3 = r6.getSemanticsOwner()
                    androidx.compose.ui.semantics.SemanticsNode r3 = r3.getUnmergedRootSemanticsNode()
                    int r3 = r3.getId()
                    int r4 = r2.intValue()
                    if (r4 != r3) goto L52
                L4e:
                    java.lang.Integer r2 = java.lang.Integer.valueOf(r1)
                L52:
                    int r2 = r2.intValue()
                    r7.mParentVirtualDescendantId = r2
                    android.view.accessibility.AccessibilityNodeInfo r3 = r7.mInfo
                    androidx.compose.ui.platform.AndroidComposeView r5 = r3
                    r3.setParent(r5, r2)
                    int r0 = r0.getSemanticsId()
                    androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat r2 = androidx.compose.ui.platform.AndroidComposeView.access$getComposeAccessibilityDelegate$p(r6)
                    androidx.collection.MutableIntIntMap r2 = r2.getIdToBeforeMap$ui()
                    int r2 = r2.getOrDefault(r0)
                    if (r2 == r1) goto L91
                    androidx.compose.ui.platform.AndroidViewsHandler r3 = r6.getAndroidViewsHandler$ui()
                    android.view.View r3 = androidx.compose.ui.platform.SemanticsUtils_androidKt.semanticsIdToView(r3, r2)
                    if (r3 == 0) goto L7f
                    r7.setTraversalBefore(r3)
                    goto L84
                L7f:
                    android.view.accessibility.AccessibilityNodeInfo r3 = r7.mInfo
                    r3.setTraversalBefore(r5, r2)
                L84:
                    android.view.accessibility.AccessibilityNodeInfo r2 = r7.mInfo
                    androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat r3 = androidx.compose.ui.platform.AndroidComposeView.access$getComposeAccessibilityDelegate$p(r6)
                    java.lang.String r3 = r3.getExtraDataTestTraversalBeforeVal$ui()
                    androidx.compose.ui.platform.AndroidComposeView.access$addExtraDataToAccessibilityNodeInfoHelper(r6, r0, r2, r3)
                L91:
                    androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat r2 = androidx.compose.ui.platform.AndroidComposeView.access$getComposeAccessibilityDelegate$p(r6)
                    androidx.collection.MutableIntIntMap r2 = r2.getIdToAfterMap$ui()
                    int r2 = r2.getOrDefault(r0)
                    if (r2 == r1) goto Lbf
                    androidx.compose.ui.platform.AndroidViewsHandler r1 = r6.getAndroidViewsHandler$ui()
                    android.view.View r1 = androidx.compose.ui.platform.SemanticsUtils_androidKt.semanticsIdToView(r1, r2)
                    if (r1 == 0) goto Lad
                    r7.setTraversalAfter(r1)
                    goto Lb2
                Lad:
                    android.view.accessibility.AccessibilityNodeInfo r1 = r7.mInfo
                    r1.setTraversalAfter(r5, r2)
                Lb2:
                    android.view.accessibility.AccessibilityNodeInfo r5 = r7.mInfo
                    androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat r7 = androidx.compose.ui.platform.AndroidComposeView.access$getComposeAccessibilityDelegate$p(r6)
                    java.lang.String r7 = r7.getExtraDataTestTraversalAfterVal$ui()
                    androidx.compose.ui.platform.AndroidComposeView.access$addExtraDataToAccessibilityNodeInfoHelper(r6, r0, r5, r7)
                Lbf:
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.platform.AndroidComposeView.AnonymousClass1.onInitializeAccessibilityNodeInfo(android.view.View, androidx.core.view.accessibility.AccessibilityNodeInfoCompat):void");
            }
        });
    }

    @Override // android.view.ViewGroup, android.view.View
    public void addFocusables(ArrayList<View> arrayList, int i, int i2) {
        if (((FocusOwnerImpl) getFocusOwner()).hasFocusableContent()) {
            super.addFocusables(arrayList, i, i2);
            if (((FocusOwnerImpl) getFocusOwner()).hasNonInteropFocusableContent() || arrayList == null) {
                return;
            }
            arrayList.remove(this);
        }
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i) {
        view.getClass();
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams == null) {
            layoutParams = generateDefaultLayoutParams();
        }
        addView(view, i, layoutParams);
    }

    @Override // android.view.View
    public void autofill(SparseArray<AutofillValue> sparseArray) {
        AndroidAutofillManager androidAutofillManager = this._autofillManager;
        if (androidAutofillManager != null) {
            androidAutofillManager.performAutofill(sparseArray);
        }
        AndroidAutofill androidAutofill = this._autofill;
        if (androidAutofill != null) {
            AndroidAutofill_androidKt.performAutofill(androidAutofill, sparseArray);
        }
    }

    public final Object boundsUpdatesAccessibilityEventLoop(Continuation continuation) {
        Object objBoundsUpdatesEventLoop$ui = this.composeAccessibilityDelegate.boundsUpdatesEventLoop$ui(continuation);
        return objBoundsUpdatesEventLoop$ui == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objBoundsUpdatesEventLoop$ui : Unit.INSTANCE;
    }

    public final Object boundsUpdatesContentCaptureEventLoop(Continuation continuation) {
        Object objBoundsUpdatesEventLoop$ui = this.contentCaptureManager.boundsUpdatesEventLoop$ui(continuation);
        return objBoundsUpdatesEventLoop$ui == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objBoundsUpdatesEventLoop$ui : Unit.INSTANCE;
    }

    /* renamed from: calculateLocalPosition-MK-Hz9U, reason: not valid java name */
    public final long m4012calculateLocalPositionMKHz9U(long j) {
        recalculateWindowPosition();
        return Matrix.m3093mapMKHz9U(this.windowToViewMatrix, j);
    }

    /* renamed from: calculatePositionInWindow-MK-Hz9U, reason: not valid java name */
    public final long m4013calculatePositionInWindowMKHz9U(long j) {
        recalculateWindowPosition();
        return Matrix.m3093mapMKHz9U(this.viewToWindowMatrix, j);
    }

    @Override // android.view.View
    public final boolean canScrollHorizontally(int i) {
        return this.composeAccessibilityDelegate.m4021canScroll0AR0LA0$ui(i, this.lastDownPointerPosition, false);
    }

    @Override // android.view.View
    public final boolean canScrollVertically(int i) {
        return this.composeAccessibilityDelegate.m4021canScroll0AR0LA0$ui(i, this.lastDownPointerPosition, true);
    }

    @Override // androidx.compose.ui.node.Owner
    public OwnedLayer createLayer(Function2 function2, Function0 function0, GraphicsLayer graphicsLayer) {
        if (graphicsLayer != null) {
            return new GraphicsLayerOwnerLayer(graphicsLayer, null, this, function2, function0);
        }
        OwnedLayer ownedLayer = (OwnedLayer) this.layerCache.pop();
        if (ownedLayer == null) {
            return new GraphicsLayerOwnerLayer(getGraphicsContext().createGraphicsLayer(), getGraphicsContext(), this, function2, function0);
        }
        ownedLayer.reuseLayer(function2, function0);
        return ownedLayer;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        if (!isAttachedToWindow()) {
            invalidateLayers(getRoot());
        }
        measureAndLayout(true);
        Snapshot.Companion.getClass();
        SnapshotKt.currentSnapshot().notifyObjectsInitialized$runtime();
        this.isDrawingContent = true;
        Trace.beginSection("AndroidOwner:draw");
        try {
            CanvasHolder canvasHolder = this.canvasHolder;
            Canvas internalCanvas = canvasHolder.getAndroidCanvas().getInternalCanvas();
            canvasHolder.getAndroidCanvas().setInternalCanvas(canvas);
            getRoot().draw$ui(canvasHolder.getAndroidCanvas(), null);
            canvasHolder.getAndroidCanvas().setInternalCanvas(internalCanvas);
            if (this.dirtyLayers.isNotEmpty()) {
                int size = this.dirtyLayers.getSize();
                for (int i = 0; i < size; i++) {
                    ((OwnedLayer) this.dirtyLayers.get(i)).updateDisplayList();
                }
            }
            if (ViewLayer.Companion.getShouldUseDispatchDraw()) {
                int iSave = canvas.save();
                canvas.clipRect(0.0f, 0.0f, 0.0f, 0.0f);
                super.dispatchDraw(canvas);
                canvas.restoreToCount(iSave);
            }
            this.dirtyLayers.clear();
            this.isDrawingContent = false;
            Trace.endSection();
            MutableObjectList mutableObjectList = this.postponedDirtyLayers;
            if (mutableObjectList != null) {
                this.dirtyLayers.addAll(mutableObjectList);
                mutableObjectList.clear();
            }
            Api35Impl.setRequestedFrameRate(this, this.currentFrameRate);
            View view = this.frameRateCategoryView;
            if (view != null) {
                Api35Impl.setRequestedFrameRate(view, this.currentFrameRateCategory);
                if (!Float.isNaN(this.currentFrameRateCategory)) {
                    view.invalidate();
                    drawChild(canvas, view, getDrawingTime());
                }
            }
            this.currentFrameRate = Float.NaN;
            this.currentFrameRateCategory = Float.NaN;
        } catch (Throwable th) {
            Trace.endSection();
            throw th;
        }
    }

    @Override // android.view.View
    public boolean dispatchGenericMotionEvent(final MotionEvent motionEvent) {
        if (this.hoverExitReceived) {
            removeCallbacks(this.sendHoverExitEvent);
            if (motionEvent.getActionMasked() == 8) {
                this.hoverExitReceived = false;
            } else {
                this.sendHoverExitEvent.run();
            }
        }
        if (isBadMotionEvent(motionEvent) || !isAttachedToWindow()) {
            return super.dispatchGenericMotionEvent(motionEvent);
        }
        if (motionEvent.getActionMasked() != 8) {
            if (!motionEvent.isFromSource(2097152)) {
                return super.dispatchGenericMotionEvent(motionEvent);
            }
            AndroidIndirectPointerEvent androidIndirectPointerEventM3740convertToIndirectPointerEventk92h6UU$ui = this.motionEventAdapter.m3740convertToIndirectPointerEventk92h6UU$ui(motionEvent, this.primaryDirectionalMotionAxisOverride);
            if (androidIndirectPointerEventM3740convertToIndirectPointerEventk92h6UU$ui != null) {
                this.indirectPointerNavigationGestureDetector.onIndirectPointerEvent(androidIndirectPointerEventM3740convertToIndirectPointerEventk92h6UU$ui, getFocusOwner().dispatchIndirectPointerEvent(androidIndirectPointerEventM3740convertToIndirectPointerEventk92h6UU$ui));
                return true;
            }
            ((FocusOwnerImpl) getFocusOwner()).dispatchIndirectPointerCancel();
            IndirectPointerNavigationGestureDetector indirectPointerNavigationGestureDetector = this.indirectPointerNavigationGestureDetector;
            indirectPointerNavigationGestureDetector.getClass();
            indirectPointerNavigationGestureDetector.primaryDirectionalMotionAxis = IndirectPointerEventPrimaryDirectionalMotionAxis.Companion.m3388getNonenZO2Niw();
            indirectPointerNavigationGestureDetector.ignoreCurrentGestureStream = true;
            return true;
        }
        if (!motionEvent.isFromSource(4194304)) {
            return (m4015handleMotionEvent8iAsVTc(motionEvent) & 4) != 0;
        }
        android.view.ViewConfiguration viewConfiguration = android.view.ViewConfiguration.get(getContext());
        float f = -motionEvent.getAxisValue(26);
        getContext();
        float scaledVerticalScrollFactor = viewConfiguration.getScaledVerticalScrollFactor() * f;
        getContext();
        float scaledHorizontalScrollFactor = viewConfiguration.getScaledHorizontalScrollFactor() * f;
        long eventTime = motionEvent.getEventTime();
        int deviceId = motionEvent.getDeviceId();
        RotaryScrollEvent rotaryScrollEvent = new RotaryScrollEvent();
        rotaryScrollEvent.verticalScrollPixels = scaledVerticalScrollFactor;
        rotaryScrollEvent.horizontalScrollPixels = scaledHorizontalScrollFactor;
        rotaryScrollEvent.uptimeMillis = eventTime;
        rotaryScrollEvent.inputDeviceId = deviceId;
        VarHandle.storeStoreFence();
        return getFocusOwner().dispatchRotaryEvent(rotaryScrollEvent, new Function0() { // from class: androidx.compose.ui.platform.AndroidComposeView$handleRotaryEvent$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(super/*android.view.ViewGroup*/.dispatchGenericMotionEvent(motionEvent));
            }
        });
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0060  */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean dispatchHoverEvent(android.view.MotionEvent r5) {
        /*
            r4 = this;
            boolean r0 = r4.hoverExitReceived
            if (r0 == 0) goto Le
            java.lang.Runnable r0 = r4.sendHoverExitEvent
            r4.removeCallbacks(r0)
            java.lang.Runnable r0 = r4.sendHoverExitEvent
            r0.run()
        Le:
            boolean r0 = isBadMotionEvent(r5)
            r1 = 0
            if (r0 != 0) goto L68
            boolean r0 = r4.isAttachedToWindow()
            if (r0 != 0) goto L1c
            goto L68
        L1c:
            androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat r0 = r4.composeAccessibilityDelegate
            r0.dispatchHoverEvent$ui(r5)
            int r0 = r5.getActionMasked()
            r2 = 7
            r3 = 1
            if (r0 == r2) goto L59
            r2 = 10
            if (r0 == r2) goto L2e
            goto L60
        L2e:
            boolean r0 = r4.isInBounds(r5)
            if (r0 == 0) goto L60
            int r0 = r5.getToolType(r1)
            r2 = 3
            if (r0 != r2) goto L42
            int r0 = r5.getButtonState()
            if (r0 == 0) goto L42
            goto L68
        L42:
            android.view.MotionEvent r0 = r4.previousMotionEvent
            if (r0 == 0) goto L49
            r0.recycle()
        L49:
            android.view.MotionEvent r5 = android.view.MotionEvent.obtainNoHistory(r5)
            r4.previousMotionEvent = r5
            r4.hoverExitReceived = r3
            java.lang.Runnable r5 = r4.sendHoverExitEvent
            r2 = 8
            r4.postDelayed(r5, r2)
            return r1
        L59:
            boolean r0 = r4.isPositionChanged(r5)
            if (r0 != 0) goto L60
            goto L68
        L60:
            int r4 = r4.m4015handleMotionEvent8iAsVTc(r5)
            r4 = r4 & r3
            if (r4 == 0) goto L68
            return r3
        L68:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.platform.AndroidComposeView.dispatchHoverEvent(android.view.MotionEvent):boolean");
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchKeyEvent(final KeyEvent keyEvent) {
        if (!isFocused()) {
            return getFocusOwner().mo2771dispatchKeyEventYhN2O0w(androidx.compose.ui.input.key.KeyEvent.m3703constructorimpl(keyEvent), new Function0() { // from class: androidx.compose.ui.platform.AndroidComposeView.dispatchKeyEvent.1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return Boolean.valueOf(AndroidComposeView.super.dispatchKeyEvent(keyEvent));
                }
            });
        }
        getComposeViewContext().getWindowInfo$ui().m4047setKeyboardModifiers5xRPYO0(keyEvent.getMetaState());
        return getFocusOwner().mo2771dispatchKeyEventYhN2O0w(androidx.compose.ui.input.key.KeyEvent.m3703constructorimpl(keyEvent), new Function0() { // from class: androidx.compose.ui.focus.FocusOwner$dispatchKeyEvent$1
            @Override // kotlin.jvm.functions.Function0
            public final /* bridge */ /* synthetic */ Object invoke() {
                return Boolean.FALSE;
            }
        }) || super.dispatchKeyEvent(keyEvent);
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchKeyEventPreIme(KeyEvent keyEvent) {
        return (isFocused() && getFocusOwner().mo2770dispatchInterceptedSoftKeyboardEventZmokQxo(androidx.compose.ui.input.key.KeyEvent.m3703constructorimpl(keyEvent))) || super.dispatchKeyEventPreIme(keyEvent);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchProvideStructure(ViewStructure viewStructure) {
        super.dispatchProvideStructure(viewStructure);
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        Object tag;
        FocusTargetNode activeFocusTargetNode;
        if (this.hoverExitReceived) {
            removeCallbacks(this.sendHoverExitEvent);
            MotionEvent motionEvent2 = this.previousMotionEvent;
            motionEvent2.getClass();
            if (motionEvent.getActionMasked() == 0 && motionEvent2.getSource() == motionEvent.getSource() && motionEvent2.getToolType(0) == motionEvent.getToolType(0)) {
                this.hoverExitReceived = false;
            } else {
                this.sendHoverExitEvent.run();
            }
        }
        if (!isBadMotionEvent(motionEvent) && isAttachedToWindow() && (motionEvent.getActionMasked() != 2 || isPositionChanged(motionEvent))) {
            int iM4015handleMotionEvent8iAsVTc = m4015handleMotionEvent8iAsVTc(motionEvent);
            if ((iM4015handleMotionEvent8iAsVTc & 2) != 0) {
                getParent().requestDisallowInterceptTouchEvent(true);
            }
            boolean z = motionEvent.getActionMasked() == 0 || motionEvent.getActionMasked() == 5;
            boolean z2 = motionEvent.isFromSource(8194) || motionEvent.isFromSource(1048584);
            if (z && z2) {
                Object parent = getParent();
                View view = parent instanceof View ? (View) parent : null;
                if (view == null || (tag = view.getTag(R.id.auto_clear_focus_behavior_tag)) == null) {
                    int iM4024getDefault4UtRPd4 = AutoClearFocusBehavior.Companion.m4024getDefault4UtRPd4();
                    AutoClearFocusBehavior autoClearFocusBehavior = new AutoClearFocusBehavior();
                    autoClearFocusBehavior.value = iM4024getDefault4UtRPd4;
                    VarHandle.storeStoreFence();
                    tag = autoClearFocusBehavior;
                }
                int iM4023getCursorBased4UtRPd4 = AutoClearFocusBehavior.Companion.m4023getCursorBased4UtRPd4();
                AutoClearFocusBehavior autoClearFocusBehavior2 = new AutoClearFocusBehavior();
                autoClearFocusBehavior2.value = iM4023getCursorBased4UtRPd4;
                VarHandle.storeStoreFence();
                if (tag.equals(autoClearFocusBehavior2) && (activeFocusTargetNode = getFocusOwner().getActiveFocusTargetNode()) != null) {
                    if (!LayoutCoordinatesKt.boundsInRoot(DelegatableNodeKt.requireLayoutCoordinates(activeFocusTargetNode)).m2847containsk4lQ0M((Float.floatToRawIntBits(motionEvent.getX()) << 32) | (Float.floatToRawIntBits(motionEvent.getY()) & 4294967295L))) {
                        FocusManager.clearFocus$default(getFocusOwner());
                    }
                }
            }
            if ((iM4015handleMotionEvent8iAsVTc & 1) != 0) {
                return true;
            }
        }
        return false;
    }

    public final void drawAndroidView(AndroidViewHolder androidViewHolder, Canvas canvas) {
        getAndroidViewsHandler$ui().drawView(androidViewHolder, canvas);
    }

    @Override // androidx.compose.ui.spatial.ExecuteDelayed
    public Object executeDelayed(long j, Function0 function0) {
        AndroidComposeView$$ExternalSyntheticLambda2 androidComposeView$$ExternalSyntheticLambda2 = new AndroidComposeView$$ExternalSyntheticLambda2(0);
        androidComposeView$$ExternalSyntheticLambda2.f$0 = function0;
        VarHandle.storeStoreFence();
        postDelayed(androidComposeView$$ExternalSyntheticLambda2, j);
        return androidComposeView$$ExternalSyntheticLambda2;
    }

    public final View findViewByAccessibilityIdTraversal(int i) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        try {
            Method declaredMethod = Class.forName(AndroidComposeViewAccessibilityDelegateCompat.ClassName).getDeclaredMethod("findViewByAccessibilityIdTraversal", Integer.TYPE);
            declaredMethod.setAccessible(true);
            Object objInvoke = declaredMethod.invoke(this, Integer.valueOf(i));
            if (objInvoke instanceof View) {
                return (View) objInvoke;
            }
        } catch (NoSuchMethodException unused) {
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.ViewGroup, android.view.ViewParent
    public View focusSearch(View view, int i) {
        Rect rectCalculateFocusRectRelativeTo;
        if (view == null || this.measureAndLayoutDelegate.getDuringMeasureLayout$ui()) {
            return super.focusSearch(view, i);
        }
        View viewFindNextFocus = FocusFinder.getInstance().findNextFocus((ViewGroup) getRootView(), view, i);
        if (viewFindNextFocus == null || !AndroidComposeView_androidKt.access$containsDescendant(this, viewFindNextFocus)) {
            viewFindNextFocus = null;
        }
        if (view != this || (rectCalculateFocusRectRelativeTo = getFocusOwner().getFocusRect()) == null) {
            rectCalculateFocusRectRelativeTo = FocusInteropUtils_androidKt.calculateFocusRectRelativeTo(view, this);
        }
        FocusDirection focusDirection = FocusInteropUtils_androidKt.toFocusDirection(i);
        int iM2759getDowndhqQ8s = focusDirection != null ? focusDirection.value : FocusDirection.Companion.m2759getDowndhqQ8s();
        final Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
        if (getFocusOwner().mo2772focusSearchULY8qGw(iM2759getDowndhqQ8s, rectCalculateFocusRectRelativeTo, new Function1() { // from class: androidx.compose.ui.platform.AndroidComposeView$focusSearch$searchResult$1
            {
                super(1);
            }

            /* JADX WARN: Type inference failed for: r1v1, types: [T, androidx.compose.ui.focus.FocusTargetNode] */
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                ref$ObjectRef.element = (FocusTargetNode) obj;
                return Boolean.TRUE;
            }
        }) == null) {
            return view;
        }
        if (ref$ObjectRef.element == 0) {
            if (viewFindNextFocus == null) {
                return super.focusSearch(view, i);
            }
        } else if (viewFindNextFocus == null || FocusOwnerImplKt.m2778is1dFocusSearch3ESFkO8(iM2759getDowndhqQ8s) || TwoDimensionalFocusSearchKt.m2806isBetterCandidateI7lrPNg(FocusTraversalKt.focusRect((FocusTargetNode) ref$ObjectRef.element), FocusInteropUtils_androidKt.calculateFocusRectRelativeTo(viewFindNextFocus, this), rectCalculateFocusRectRelativeTo, iM2759getDowndhqQ8s)) {
            return this;
        }
        return viewFindNextFocus;
    }

    @Override // androidx.compose.ui.platform.ViewRootForTest
    public final void forceAccessibilityForTesting(boolean z) {
        this.composeAccessibilityDelegate.setAccessibilityForceEnabledForTesting$ui(z);
    }

    @Override // androidx.compose.ui.node.Owner
    public void forceMeasureTheSubtree(LayoutNode layoutNode, boolean z) {
        this.measureAndLayoutDelegate.forceMeasureTheSubtree(layoutNode, z);
    }

    public final AndroidViewsHandler getAndroidViewsHandler$ui() {
        if (this._androidViewsHandler == null) {
            AndroidViewsHandler androidViewsHandler = new AndroidViewsHandler(getContext());
            this._androidViewsHandler = androidViewsHandler;
            addView(androidViewsHandler);
            requestLayout();
        }
        AndroidViewsHandler androidViewsHandler2 = this._androidViewsHandler;
        androidViewsHandler2.getClass();
        return androidViewsHandler2;
    }

    @Override // androidx.compose.ui.node.Owner
    public Autofill getAutofill() {
        return this._autofill;
    }

    @Override // androidx.compose.ui.node.Owner
    public androidx.compose.ui.autofill.AutofillManager getAutofillManager() {
        return this._autofillManager;
    }

    @Override // androidx.compose.ui.node.Owner
    public AutofillTree getAutofillTree() {
        return this.autofillTree;
    }

    public final ComposeViewContext getComposeViewContext() {
        return get_composeViewContext();
    }

    public final boolean getComposeViewContextIncrementedDuringInit$ui() {
        return this.composeViewContextIncrementedDuringInit;
    }

    public final Configuration getConfiguration() {
        return (Configuration) this.configuration$delegate.getValue();
    }

    public final AndroidContentCaptureManager getContentCaptureManager$ui() {
        return this.contentCaptureManager;
    }

    @Override // androidx.compose.ui.node.Owner
    public CoroutineContext getCoroutineContext() {
        return this.coroutineContext;
    }

    @Override // androidx.compose.ui.node.Owner, androidx.compose.ui.platform.ViewRootForTest, androidx.compose.ui.node.RootForTest
    public Density getDensity() {
        return (Density) this.density$delegate.getValue();
    }

    @Override // androidx.compose.ui.focus.PlatformFocusOwner
    public Rect getEmbeddedViewFocusRect() {
        if (isFocused()) {
            return getFocusOwner().getFocusRect();
        }
        View viewFindFocus = findFocus();
        if (viewFindFocus != null) {
            return FocusInteropUtils_androidKt.calculateFocusRectRelativeTo(viewFindFocus, this);
        }
        return null;
    }

    @Override // androidx.compose.ui.node.Owner
    public FocusOwner getFocusOwner() {
        return this.focusOwner;
    }

    @Override // android.view.View
    public void getFocusedRect(android.graphics.Rect rect) {
        Rect embeddedViewFocusRect = getEmbeddedViewFocusRect();
        if (embeddedViewFocusRect != null) {
            rect.left = Math.round(embeddedViewFocusRect.getLeft());
            rect.top = Math.round(embeddedViewFocusRect.getTop());
            rect.right = Math.round(embeddedViewFocusRect.getRight());
            rect.bottom = Math.round(embeddedViewFocusRect.getBottom());
            return;
        }
        if (Intrinsics.areEqual(getFocusOwner().mo2772focusSearchULY8qGw(FocusDirection.Companion.m2759getDowndhqQ8s(), null, new Function1() { // from class: androidx.compose.ui.platform.AndroidComposeView.getFocusedRect.1
            @Override // kotlin.jvm.functions.Function1
            public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
                return Boolean.TRUE;
            }
        }), Boolean.TRUE)) {
            super.getFocusedRect(rect);
        } else {
            rect.set(Integer.MIN_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE);
        }
    }

    @Override // androidx.compose.ui.node.Owner
    public FontFamily.Resolver getFontFamilyResolver() {
        return (FontFamily.Resolver) this.fontFamilyResolver$delegate.getValue();
    }

    @Override // androidx.compose.ui.node.Owner
    public Font.ResourceLoader getFontLoader() {
        return this.fontLoader;
    }

    public final LifecycleRetainedValuesStoreOwner.FrameEndScheduler getFrameEndScheduler$ui() {
        return this.frameEndScheduler;
    }

    @Override // androidx.compose.ui.node.Owner
    public GraphicsContext getGraphicsContext() {
        return this.graphicsContext;
    }

    @Override // androidx.compose.ui.node.Owner
    public HapticFeedback getHapticFeedBack() {
        return this.hapticFeedBack;
    }

    @Override // androidx.compose.ui.platform.ViewRootForTest
    public boolean getHasPendingMeasureOrLayout() {
        return this.measureAndLayoutDelegate.getHasPendingMeasureOrLayout() || !this.outOfFrameQueue.isEmpty();
    }

    @Override // android.view.View
    public int getImportantForAutofill() {
        return 1;
    }

    @Override // androidx.compose.ui.node.Owner
    public InputModeManager getInputModeManager() {
        return this._inputModeManager;
    }

    public final InsetsListener getInsetsListener() {
        return this.insetsListener;
    }

    public final long getLastMatrixRecalculationAnimationTime$ui() {
        return this.lastMatrixRecalculationAnimationTime;
    }

    @Override // android.view.View, android.view.ViewParent, androidx.compose.ui.node.Owner
    public LayoutDirection getLayoutDirection() {
        return (LayoutDirection) this.layoutDirection$delegate.getValue();
    }

    @Override // androidx.compose.ui.node.Owner
    public LocaleList getLocaleList() {
        return (LocaleList) this.localeList$delegate.getValue();
    }

    @Override // androidx.compose.ui.node.Owner
    public long getMeasureIteration() {
        return this.measureAndLayoutDelegate.getMeasureIteration();
    }

    @Override // androidx.compose.ui.node.Owner
    public ModifierLocalManager getModifierLocalManager() {
        return this.modifierLocalManager;
    }

    @Override // androidx.compose.ui.node.Owner
    public AndroidComposeView getOutOfFrameExecutor() {
        if (isAttachedToWindow()) {
            return this;
        }
        return null;
    }

    @Override // androidx.compose.ui.node.Owner
    public Placeable.PlacementScope getPlacementScope() {
        return PlaceableKt.PlacementScope(this);
    }

    @Override // androidx.compose.ui.node.Owner
    public PointerIconService getPointerIconService() {
        return this.pointerIconService;
    }

    /* renamed from: getPrimaryDirectionalMotionAxisOverride-dqNNBbU$ui, reason: not valid java name */
    public final IndirectPointerEventPrimaryDirectionalMotionAxis m4014getPrimaryDirectionalMotionAxisOverridedqNNBbU$ui() {
        return this.primaryDirectionalMotionAxisOverride;
    }

    @Override // androidx.compose.ui.node.Owner
    public RectManager getRectManager() {
        return this.rectManager;
    }

    @Override // androidx.compose.ui.node.Owner
    public RetainedValuesStore getRetainedValuesStore() {
        return this.retainedValuesStore;
    }

    @Override // androidx.compose.ui.node.Owner
    public LayoutNode getRoot() {
        return this.root;
    }

    @Override // androidx.compose.ui.node.Owner
    public RootForTest getRootForTest() {
        return this;
    }

    public final boolean getScrollCaptureInProgress$ui() {
        ScrollCapture scrollCapture = this.scrollCapture;
        if (scrollCapture != null) {
            return scrollCapture.getScrollCaptureInProgress();
        }
        return false;
    }

    @Override // androidx.compose.ui.node.Owner, androidx.compose.ui.platform.ViewRootForTest, androidx.compose.ui.node.RootForTest
    public SemanticsOwner getSemanticsOwner() {
        return this.semanticsOwner;
    }

    @Override // androidx.compose.ui.node.Owner
    public LayoutNodeDrawScope getSharedDrawScope() {
        return this.sharedDrawScope;
    }

    @Override // androidx.compose.ui.node.Owner
    public boolean getShowLayoutBounds() {
        return Api30Impl.INSTANCE.isShowingLayoutBounds(this);
    }

    @Override // androidx.compose.ui.node.Owner
    public OwnerSnapshotObserver getSnapshotObserver() {
        return this.snapshotObserver;
    }

    @Override // androidx.compose.ui.node.Owner
    public SoftwareKeyboardController getSoftwareKeyboardController() {
        SoftwareKeyboardController softwareKeyboardController = this._softwareKeyboardController;
        if (softwareKeyboardController != null) {
            return softwareKeyboardController;
        }
        DelegatingSoftwareKeyboardController delegatingSoftwareKeyboardController = new DelegatingSoftwareKeyboardController(getTextInputService());
        this._softwareKeyboardController = delegatingSoftwareKeyboardController;
        return delegatingSoftwareKeyboardController;
    }

    @Override // androidx.compose.ui.node.Owner, androidx.compose.ui.platform.ViewRootForTest, androidx.compose.ui.node.RootForTest
    public TextInputService getTextInputService() {
        TextInputService textInputService = this._textInputService;
        if (textInputService != null) {
            return textInputService;
        }
        TextInputService textInputService2 = new TextInputService((PlatformTextInputService) AndroidComposeView_androidKt.getPlatformTextInputServiceInterceptor().invoke(getLegacyTextInputServiceAndroid()));
        this._textInputService = textInputService2;
        return textInputService2;
    }

    @Override // androidx.compose.ui.node.Owner
    public TextToolbar getTextToolbar() {
        return this.textToolbar;
    }

    public final RootForTest.UncaughtExceptionHandler getUncaughtExceptionHandler$ui() {
        return null;
    }

    @Override // androidx.compose.ui.platform.ViewRootForTest
    public View getView() {
        return this;
    }

    @Override // androidx.compose.ui.node.Owner
    public ViewConfiguration getViewConfiguration() {
        return this.viewConfiguration;
    }

    public final ViewTreeOwners getViewTreeOwners() {
        return (ViewTreeOwners) this.viewTreeOwners$delegate.getValue();
    }

    @Override // androidx.compose.ui.node.Owner
    public WindowInfo getWindowInfo() {
        return getComposeViewContext().getWindowInfo$ui();
    }

    public final AndroidAutofillManager get_autofillManager$ui() {
        return this._autofillManager;
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x0079  */
    /* renamed from: handleMotionEvent-8iAsVTc, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int m4015handleMotionEvent8iAsVTc(android.view.MotionEvent r17) {
        /*
            Method dump skipped, instructions count: 392
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.platform.AndroidComposeView.m4015handleMotionEvent8iAsVTc(android.view.MotionEvent):int");
    }

    @Override // androidx.compose.ui.platform.ViewRootForTest
    public final void invalidateDescendants() {
        invalidateLayers(getRoot());
    }

    public final void invalidateLayoutNodeMeasurement(LayoutNode layoutNode) {
        this.measureAndLayoutDelegate.requestRemeasure(layoutNode, false);
        MutableVector mutableVector = layoutNode.get_children$ui();
        Object[] objArr = mutableVector.content;
        int size = mutableVector.getSize();
        for (int i = 0; i < size; i++) {
            invalidateLayoutNodeMeasurement((LayoutNode) objArr[i]);
        }
    }

    public final boolean isInBounds(MotionEvent motionEvent) {
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        return 0.0f <= x && x <= ((float) getWidth()) && 0.0f <= y && y <= ((float) getHeight());
    }

    @Override // androidx.compose.ui.platform.ViewRootForTest
    public final boolean isLifecycleInResumedState() {
        Lifecycle lifecycle;
        LifecycleOwner lifecycleOwner$ui = getComposeViewContext().getLifecycleOwner$ui();
        return ((lifecycleOwner$ui == null || (lifecycle = lifecycleOwner$ui.getLifecycle()) == null) ? null : lifecycle.getCurrentState()) == Lifecycle.State.RESUMED;
    }

    public final boolean isPositionChanged(MotionEvent motionEvent) {
        MotionEvent motionEvent2;
        return (motionEvent.getPointerCount() == 1 && (motionEvent2 = this.previousMotionEvent) != null && motionEvent2.getPointerCount() == motionEvent.getPointerCount() && motionEvent.getRawX() == motionEvent2.getRawX() && motionEvent.getRawY() == motionEvent2.getRawY()) ? false : true;
    }

    @Override // androidx.compose.ui.input.pointer.MatrixPositionCalculator
    /* renamed from: localToScreen-58bKbWc */
    public void mo3739localToScreen58bKbWc(float[] fArr) {
        recalculateWindowPosition();
        Matrix.m3102timesAssign58bKbWc(fArr, this.viewToWindowMatrix);
        float fIntBitsToFloat = Float.intBitsToFloat((int) (this.windowPosition >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (this.windowPosition & 4294967295L));
        float[] fArr2 = this.tmpMatrix;
        int i = AndroidComposeView_androidKt.$r8$clinit;
        Matrix.m3096resetimpl(fArr2);
        Matrix.m3104translateimpl(fArr2, fIntBitsToFloat, fIntBitsToFloat2);
        float fM4022dotp89u6pk = AndroidComposeView_androidKt.m4022dotp89u6pk(0, 0, fArr2, fArr);
        float fM4022dotp89u6pk2 = AndroidComposeView_androidKt.m4022dotp89u6pk(0, 1, fArr2, fArr);
        float fM4022dotp89u6pk3 = AndroidComposeView_androidKt.m4022dotp89u6pk(0, 2, fArr2, fArr);
        float fM4022dotp89u6pk4 = AndroidComposeView_androidKt.m4022dotp89u6pk(0, 3, fArr2, fArr);
        float fM4022dotp89u6pk5 = AndroidComposeView_androidKt.m4022dotp89u6pk(1, 0, fArr2, fArr);
        float fM4022dotp89u6pk6 = AndroidComposeView_androidKt.m4022dotp89u6pk(1, 1, fArr2, fArr);
        float fM4022dotp89u6pk7 = AndroidComposeView_androidKt.m4022dotp89u6pk(1, 2, fArr2, fArr);
        float fM4022dotp89u6pk8 = AndroidComposeView_androidKt.m4022dotp89u6pk(1, 3, fArr2, fArr);
        float fM4022dotp89u6pk9 = AndroidComposeView_androidKt.m4022dotp89u6pk(2, 0, fArr2, fArr);
        float fM4022dotp89u6pk10 = AndroidComposeView_androidKt.m4022dotp89u6pk(2, 1, fArr2, fArr);
        float fM4022dotp89u6pk11 = AndroidComposeView_androidKt.m4022dotp89u6pk(2, 2, fArr2, fArr);
        float fM4022dotp89u6pk12 = AndroidComposeView_androidKt.m4022dotp89u6pk(2, 3, fArr2, fArr);
        float fM4022dotp89u6pk13 = AndroidComposeView_androidKt.m4022dotp89u6pk(3, 0, fArr2, fArr);
        float fM4022dotp89u6pk14 = AndroidComposeView_androidKt.m4022dotp89u6pk(3, 1, fArr2, fArr);
        float fM4022dotp89u6pk15 = AndroidComposeView_androidKt.m4022dotp89u6pk(3, 2, fArr2, fArr);
        float fM4022dotp89u6pk16 = AndroidComposeView_androidKt.m4022dotp89u6pk(3, 3, fArr2, fArr);
        fArr[0] = fM4022dotp89u6pk;
        fArr[1] = fM4022dotp89u6pk2;
        fArr[2] = fM4022dotp89u6pk3;
        fArr[3] = fM4022dotp89u6pk4;
        fArr[4] = fM4022dotp89u6pk5;
        fArr[5] = fM4022dotp89u6pk6;
        fArr[6] = fM4022dotp89u6pk7;
        fArr[7] = fM4022dotp89u6pk8;
        fArr[8] = fM4022dotp89u6pk9;
        fArr[9] = fM4022dotp89u6pk10;
        fArr[10] = fM4022dotp89u6pk11;
        fArr[11] = fM4022dotp89u6pk12;
        fArr[12] = fM4022dotp89u6pk13;
        fArr[13] = fM4022dotp89u6pk14;
        fArr[14] = fM4022dotp89u6pk15;
        fArr[15] = fM4022dotp89u6pk16;
    }

    /* renamed from: localToScreen-MK-Hz9U, reason: not valid java name */
    public final long m4016localToScreenMKHz9U(long j) {
        recalculateWindowPosition();
        long jM3093mapMKHz9U = Matrix.m3093mapMKHz9U(this.viewToWindowMatrix, j);
        float fIntBitsToFloat = Float.intBitsToFloat((int) (this.windowPosition >> 32)) + Float.intBitsToFloat((int) (jM3093mapMKHz9U >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (this.windowPosition & 4294967295L)) + Float.intBitsToFloat((int) (jM3093mapMKHz9U & 4294967295L));
        return (Float.floatToRawIntBits(fIntBitsToFloat) << 32) | (Float.floatToRawIntBits(fIntBitsToFloat2) & 4294967295L);
    }

    public final void measureAndLayout(boolean z) {
        if (this.measureAndLayoutDelegate.getHasPendingMeasureOrLayout() || this.measureAndLayoutDelegate.getHasPendingOnPositionedCallbacks()) {
            Trace.beginSection("AndroidOwner:measureAndLayout");
            try {
                if (this.measureAndLayoutDelegate.measureAndLayout(z ? this.resendMotionEventOnLayout : this.layoutChildViewsIfNeeded)) {
                    requestLayout();
                }
                this.measureAndLayoutDelegate.dispatchOnPositionedCallbacks(false);
                getRectManager().dispatchCallbacks();
                if (this.isPendingInteropViewLayoutChangeDispatch) {
                    getViewTreeObserver().dispatchOnGlobalLayout();
                    this.isPendingInteropViewLayoutChangeDispatch = false;
                }
            } finally {
                Trace.endSection();
            }
        }
    }

    @Override // androidx.compose.ui.node.Owner
    /* renamed from: measureAndLayout-0kLqBqw */
    public void mo3997measureAndLayout0kLqBqw(LayoutNode layoutNode, long j) {
        Trace.beginSection("AndroidOwner:measureAndLayout");
        try {
            this.measureAndLayoutDelegate.m3957measureAndLayout0kLqBqw(layoutNode, j);
            if (!this.measureAndLayoutDelegate.getHasPendingMeasureOrLayout()) {
                this.measureAndLayoutDelegate.dispatchOnPositionedCallbacks(false);
                getRectManager().dispatchCallbacks();
                this.layoutChildViewsIfNeeded.invoke();
                if (this.isPendingInteropViewLayoutChangeDispatch) {
                    getViewTreeObserver().dispatchOnGlobalLayout();
                    this.isPendingInteropViewLayoutChangeDispatch = false;
                }
            }
        } finally {
            Trace.endSection();
        }
    }

    @Override // androidx.compose.ui.platform.ViewRootForTest
    public final void measureAndLayoutForTest() {
        measureAndLayout(true);
        Handler handler = getHandler();
        if (handler != null) {
            handler.removeCallbacks(this.outOfFrameRunnable);
        }
        this.outOfFrameRunnable.run();
    }

    /* renamed from: moveFocusInChildren-3ESFkO8, reason: not valid java name */
    public final boolean m4017moveFocusInChildren3ESFkO8(int i) {
        FocusDirection.Companion companion = FocusDirection.Companion;
        if (i != companion.m2760getEnterdhqQ8s() && i != companion.m2761getExitdhqQ8s()) {
            Integer numM2767toAndroidFocusDirection3ESFkO8 = FocusInteropUtils_androidKt.m2767toAndroidFocusDirection3ESFkO8(i);
            if (numM2767toAndroidFocusDirection3ESFkO8 == null) {
                throw AndroidAutofill$$ExternalSyntheticOutline0.m("Invalid focus direction");
            }
            int iIntValue = numM2767toAndroidFocusDirection3ESFkO8.intValue();
            FocusTargetNode activeFocusTargetNode = getFocusOwner().getActiveFocusTargetNode();
            if (activeFocusTargetNode == null) {
                Path$$ExternalSyntheticBUOutline0.m$1("findNextViewInEmbeddedView called when owner does not have anything focused.");
                return false;
            }
            Integer numM2767toAndroidFocusDirection3ESFkO82 = FocusInteropUtils_androidKt.m2767toAndroidFocusDirection3ESFkO8(i);
            if (numM2767toAndroidFocusDirection3ESFkO82 == null) {
                throw AndroidAutofill$$ExternalSyntheticOutline0.m("Invalid focus direction");
            }
            int iIntValue2 = numM2767toAndroidFocusDirection3ESFkO82.intValue();
            View interopView = DelegatableNodeKt.requireLayoutNode(activeFocusTargetNode).getInteropView();
            View viewFindNextFocus = FocusFinder.getInstance().findNextFocus((ViewGroup) getRootView(), findFocus(), iIntValue2);
            if (viewFindNextFocus == null || interopView == null || !AndroidComposeView_androidKt.access$containsDescendant(interopView, viewFindNextFocus)) {
                viewFindNextFocus = null;
            }
            if (viewFindNextFocus != null) {
                return FocusInteropUtils_androidKt.requestInteropFocus(viewFindNextFocus, Integer.valueOf(iIntValue), null);
            }
        }
        return false;
    }

    public final void notifyLayerIsDirty$ui(OwnedLayer ownedLayer, boolean z) {
        boolean z2 = this.isDrawingContent;
        if (!z) {
            if (z2) {
                return;
            }
            this.dirtyLayers.remove(ownedLayer);
            MutableObjectList mutableObjectList = this.postponedDirtyLayers;
            if (mutableObjectList != null) {
                mutableObjectList.remove(ownedLayer);
                return;
            }
            return;
        }
        if (!z2) {
            this.dirtyLayers.add(ownedLayer);
            return;
        }
        MutableObjectList mutableObjectList2 = this.postponedDirtyLayers;
        if (mutableObjectList2 == null) {
            mutableObjectList2 = new MutableObjectList();
            this.postponedDirtyLayers = mutableObjectList2;
        }
        mutableObjectList2.add(ownedLayer);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        RetainedValuesStore retainedValuesStore;
        super.onAttachedToWindow();
        setAttached(true);
        if (ComposeView_androidKt.getAreWindowInsetsRulersEnabled()) {
            this.insetsListener.onViewAttachedToWindow(this);
        }
        if (!this.composeViewContextIncrementedDuringInit) {
            getComposeViewContext().incrementViewCount$ui();
        }
        this.composeViewContextIncrementedDuringInit = false;
        invalidateLayoutNodeMeasurement(getRoot());
        invalidateLayers(getRoot());
        getSnapshotObserver().startObserving$ui();
        AndroidAutofill androidAutofill = this._autofill;
        if (androidAutofill != null) {
            AutofillCallback.INSTANCE.register(androidAutofill);
        }
        AndroidComposeView outOfFrameExecutor = getOutOfFrameExecutor();
        if (outOfFrameExecutor == null) {
            Path$$ExternalSyntheticBUOutline0.m$1("Expected the view to be attached to window.");
            return;
        }
        outOfFrameExecutor.schedule(new Function0() { // from class: androidx.compose.ui.platform.AndroidComposeView.onAttachedToWindow.3
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Companion companion = AndroidComposeView.Companion;
                AndroidComposeView androidComposeView = AndroidComposeView.this;
                companion.getClass();
                if (androidComposeView.isAttachedToWindow()) {
                    if (AndroidComposeView.systemPropertiesChangedRunnable == null) {
                        AndroidComposeView$Companion$$ExternalSyntheticLambda0 androidComposeView$Companion$$ExternalSyntheticLambda0 = new AndroidComposeView$Companion$$ExternalSyntheticLambda0();
                        AndroidComposeView.systemPropertiesChangedRunnable = androidComposeView$Companion$$ExternalSyntheticLambda0;
                        StrictMode.VmPolicy vmPolicy = StrictMode.getVmPolicy();
                        try {
                            if (AndroidComposeView.systemPropertiesClass == null) {
                                AndroidComposeView.systemPropertiesClass = Class.forName("android.os.SystemProperties");
                            }
                            if (AndroidComposeView.addChangeCallbackMethod == null) {
                                StrictMode.setVmPolicy(StrictMode.VmPolicy.LAX);
                                Class cls = AndroidComposeView.systemPropertiesClass;
                                AndroidComposeView.addChangeCallbackMethod = cls != null ? cls.getDeclaredMethod("addChangeCallback", Runnable.class) : null;
                            }
                            Method method = AndroidComposeView.addChangeCallbackMethod;
                            if (method != null) {
                                method.invoke(null, androidComposeView$Companion$$ExternalSyntheticLambda0);
                            }
                        } catch (Throwable unused) {
                        }
                        StrictMode.setVmPolicy(vmPolicy);
                    }
                    synchronized (AndroidComposeView.composeViews) {
                        AndroidComposeView.composeViews.add(androidComposeView);
                    }
                }
                return Unit.INSTANCE;
            }
        });
        LifecycleOwner lifecycleOwner$ui = getComposeViewContext().getLifecycleOwner$ui();
        ViewModelStoreOwner viewModelStoreOwner$ui = getComposeViewContext().getViewModelStoreOwner$ui();
        LifecycleRetainedValuesStoreOwner.FrameEndScheduler frameEndScheduler = this.frameEndScheduler;
        if (lifecycleOwner$ui == null || viewModelStoreOwner$ui == null || frameEndScheduler == null) {
            retainedValuesStore = null;
        } else {
            LifecycleRetainedValuesStoreOwner.RetainedValuesStoreEntry orCreateRetainedValuesStoreEntry = ((LifecycleRetainedValuesStoreOwner) ViewModelProvider.Companion.create(viewModelStoreOwner$ui.getViewModelStore(), new ViewModelProvider.NewInstanceFactory(), CreationExtras.Empty.INSTANCE).get(Reflection.getOrCreateKotlinClass(LifecycleRetainedValuesStoreOwner.class))).getOrCreateRetainedValuesStoreEntry(((View) getParent()).getId());
            this.lifecycleRetainedValuesStoreOwnerEntry = orCreateRetainedValuesStoreEntry;
            retainedValuesStore = orCreateRetainedValuesStoreEntry.getRetainedValuesStore();
        }
        if (retainedValuesStore == null) {
            retainedValuesStore = ForgetfulRetainedValuesStore.INSTANCE;
        }
        this.retainedValuesStore = retainedValuesStore;
        Function1 function1 = this.onReadyForComposition;
        if (function1 != null) {
            function1.invoke(getComposeViewContext());
            this.onReadyForComposition = null;
        }
        Lifecycle lifecycle = getComposeViewContext().getLifecycleOwner$ui().getLifecycle();
        lifecycle.addObserver(this);
        lifecycle.addObserver(this.contentCaptureManager);
        this._inputModeManager.m3383setInputModeiuPiT84(isInTouchMode() ? InputMode.Companion.m3381getTouchaOaMEAU() : InputMode.Companion.m3380getKeyboardaOaMEAU());
        getViewTreeObserver().addOnGlobalLayoutListener(this);
        getViewTreeObserver().addOnScrollChangedListener(this);
        getViewTreeObserver().addOnTouchModeChangeListener(this);
        AndroidComposeViewTranslationCallbackS.INSTANCE.setViewTranslationCallback(this);
        AndroidAutofillManager androidAutofillManager = this._autofillManager;
        if (androidAutofillManager != null) {
            getFocusOwner().getListeners().add(androidAutofillManager);
            getSemanticsOwner().getListeners$ui().add(androidAutofillManager);
        }
        getFocusOwner().getListeners().add(this);
    }

    @Override // android.view.View
    public final boolean onCheckIsTextEditor() {
        AndroidPlatformTextInputSession androidPlatformTextInputSession = (AndroidPlatformTextInputSession) SessionMutex.m2720getCurrentSessionimpl(this.textInputSessionMutex);
        return androidPlatformTextInputSession == null ? getLegacyTextInputServiceAndroid().editorHasFocus : androidPlatformTextInputSession.isReadyForConnection();
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        MutableState mutableState;
        super.onConfigurationChanged(configuration);
        Configuration configuration2 = getConfiguration();
        if (Intrinsics.areEqual(configuration2, configuration)) {
            return;
        }
        setConfiguration(new Configuration(configuration));
        if (configuration2.fontScale != configuration.fontScale || configuration2.densityDpi != configuration.densityDpi) {
            setDensity(AndroidDensity_androidKt.Density(getContext()));
        }
        int i = AndroidComposeView_androidKt.$r8$clinit;
        if ((configuration2.diff(configuration) & (-1342235264)) == 0 || (mutableState = this._windowInfo._containerSize) == null) {
            return;
        }
        mutableState.setValue(AndroidWindowInfo_androidKt.calculateWindowSize(this));
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public /* bridge */ /* synthetic */ void onCreate(LifecycleOwner lifecycleOwner) {
        super.onCreate(lifecycleOwner);
    }

    @Override // android.view.View
    public InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        AndroidPlatformTextInputSession androidPlatformTextInputSession = (AndroidPlatformTextInputSession) SessionMutex.m2720getCurrentSessionimpl(this.textInputSessionMutex);
        return androidPlatformTextInputSession == null ? getLegacyTextInputServiceAndroid().createInputConnection(editorInfo) : androidPlatformTextInputSession.createInputConnection(editorInfo);
    }

    @Override // android.view.View
    public void onCreateVirtualViewTranslationRequests(long[] jArr, int[] iArr, Consumer<ViewTranslationRequest> consumer) {
        this.contentCaptureManager.onCreateVirtualViewTranslationRequests$ui(jArr, iArr, consumer);
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public /* bridge */ /* synthetic */ void onDestroy(LifecycleOwner lifecycleOwner) {
        super.onDestroy(lifecycleOwner);
    }

    @Override // androidx.compose.ui.node.Owner
    public void onDetach(LayoutNode layoutNode) {
        getLayoutNodes().remove(layoutNode.getSemanticsId());
        this.measureAndLayoutDelegate.onNodeDetached(layoutNode);
        this.observationClearRequested = true;
        AndroidAutofillManager androidAutofillManager = this._autofillManager;
        if (androidAutofillManager != null) {
            androidAutofillManager.onDetach$ui(layoutNode);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        setAttached(false);
        if (ComposeView_androidKt.getAreWindowInsetsRulersEnabled()) {
            this.insetsListener.onViewDetachedFromWindow(this);
        }
        View view = this.frameRateCategoryView;
        if (view != null) {
            removeView(view);
        }
        Companion.getClass();
        MutableObjectList mutableObjectList = composeViews;
        synchronized (mutableObjectList) {
            mutableObjectList.remove(this);
        }
        getComposeViewContext().decrementViewCount$ui();
        getSnapshotObserver().stopObserving$ui();
        Lifecycle lifecycle = getComposeViewContext().getLifecycleOwner$ui().getLifecycle();
        lifecycle.removeObserver(this.contentCaptureManager);
        lifecycle.removeObserver(this);
        AndroidAutofill androidAutofill = this._autofill;
        if (androidAutofill != null) {
            AutofillCallback.INSTANCE.unregister(androidAutofill);
        }
        getViewTreeObserver().removeOnGlobalLayoutListener(this);
        getViewTreeObserver().removeOnScrollChangedListener(this);
        getViewTreeObserver().removeOnTouchModeChangeListener(this);
        LifecycleRetainedValuesStoreOwner.RetainedValuesStoreEntry retainedValuesStoreEntry = this.lifecycleRetainedValuesStoreOwnerEntry;
        if (retainedValuesStoreEntry != null) {
            retainedValuesStoreEntry.isInUse = false;
        }
        this.lifecycleRetainedValuesStoreOwnerEntry = null;
        AndroidComposeViewTranslationCallbackS.INSTANCE.clearViewTranslationCallback(this);
        AndroidAutofillManager androidAutofillManager = this._autofillManager;
        if (androidAutofillManager != null) {
            getSemanticsOwner().getListeners$ui().remove(androidAutofillManager);
            getFocusOwner().getListeners().remove(androidAutofillManager);
        }
        getRectManager().resetOffsets();
        getRectManager().dispatchCallbacks();
        getRectManager().removeScheduledCallback();
        getFocusOwner().getListeners().remove(this);
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
    }

    public final void onEndApplyChanges() {
        MutableObjectList mutableObjectList;
        if (this.observationClearRequested) {
            getSnapshotObserver().clearInvalidObservations$ui();
            this.observationClearRequested = false;
        }
        AndroidViewsHandler androidViewsHandler = this._androidViewsHandler;
        if (androidViewsHandler != null) {
            clearChildInvalidObservations(androidViewsHandler);
        }
        AndroidAutofillManager androidAutofillManager = this._autofillManager;
        if (androidAutofillManager != null) {
            androidAutofillManager.onEndApplyChanges$ui();
        }
        while (this.endApplyChangesListeners.isNotEmpty() && this.endApplyChangesListeners.get(0) != null) {
            int size = this.endApplyChangesListeners.getSize();
            int i = 0;
            while (true) {
                mutableObjectList = this.endApplyChangesListeners;
                if (i < size) {
                    Function0 function0 = (Function0) mutableObjectList.get(i);
                    this.endApplyChangesListeners.set(i, null);
                    if (function0 != null) {
                        function0.invoke();
                    }
                    i++;
                }
            }
            mutableObjectList.removeRange(0, size);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.compose.ui.focus.FocusListener
    public void onFocusChanged(FocusTargetModifierNode focusTargetModifierNode, FocusTargetModifierNode focusTargetModifierNode2) {
        NodeChain nodes$ui;
        boolean z;
        NodeChain nodes$ui2;
        boolean z2;
        if (focusTargetModifierNode != 0) {
            Modifier.Node node = (Modifier.Node) focusTargetModifierNode;
            if (!node.getNode().isAttached) {
                InlineClassHelperKt.throwIllegalStateException("visitAncestors called on an unattached node");
            }
            Modifier.Node node2 = node.getNode();
            LayoutNode layoutNodeRequireLayoutNode = DelegatableNodeKt.requireLayoutNode(focusTargetModifierNode);
            MutableScatterSet mutableScatterSet = null;
            ArrayList arrayList = null;
            while (layoutNodeRequireLayoutNode != null) {
                if ((BeyondBoundsLayoutKt$$ExternalSyntheticOutline0.m(layoutNodeRequireLayoutNode) & 2097152) != 0) {
                    while (node2 != null) {
                        if ((node2.getKindSet$ui() & 2097152) != 0) {
                            Modifier.Node nodeAccess$pop = node2;
                            MutableVector mutableVector = null;
                            while (nodeAccess$pop != null) {
                                if (nodeAccess$pop instanceof IndirectPointerInputModifierNode) {
                                    if (arrayList == null) {
                                        arrayList = new ArrayList();
                                    }
                                    arrayList.add(nodeAccess$pop);
                                    z2 = false;
                                } else {
                                    z2 = true;
                                }
                                if (z2 && (nodeAccess$pop.getKindSet$ui() & 2097152) != 0 && (nodeAccess$pop instanceof DelegatingNode)) {
                                    int i = 0;
                                    for (Modifier.Node delegate$ui = ((DelegatingNode) nodeAccess$pop).getDelegate$ui(); delegate$ui != null; delegate$ui = delegate$ui.getChild$ui()) {
                                        if ((delegate$ui.getKindSet$ui() & 2097152) != 0) {
                                            i++;
                                            if (i == 1) {
                                                nodeAccess$pop = delegate$ui;
                                            } else {
                                                if (mutableVector == null) {
                                                    mutableVector = new MutableVector(new Modifier.Node[16], 0);
                                                }
                                                if (nodeAccess$pop != null) {
                                                    mutableVector.add(nodeAccess$pop);
                                                    nodeAccess$pop = null;
                                                }
                                                mutableVector.add(delegate$ui);
                                            }
                                        }
                                    }
                                    if (i == 1) {
                                    }
                                }
                                nodeAccess$pop = DelegatableNodeKt.access$pop(mutableVector);
                            }
                        }
                        node2 = node2.getParent$ui();
                    }
                }
                layoutNodeRequireLayoutNode = layoutNodeRequireLayoutNode.getParent$ui();
                node2 = (layoutNodeRequireLayoutNode == null || (nodes$ui2 = layoutNodeRequireLayoutNode.getNodes$ui()) == null) ? null : nodes$ui2.getTail$ui();
            }
            if (arrayList == null) {
                return;
            }
            if (focusTargetModifierNode2 != 0) {
                Modifier.Node node3 = (Modifier.Node) focusTargetModifierNode2;
                if (!node3.getNode().isAttached) {
                    InlineClassHelperKt.throwIllegalStateException("visitAncestors called on an unattached node");
                }
                Modifier.Node node4 = node3.getNode();
                LayoutNode layoutNodeRequireLayoutNode2 = DelegatableNodeKt.requireLayoutNode(focusTargetModifierNode2);
                MutableScatterSet mutableScatterSetMutableScatterSetOf = null;
                while (layoutNodeRequireLayoutNode2 != null) {
                    if ((BeyondBoundsLayoutKt$$ExternalSyntheticOutline0.m(layoutNodeRequireLayoutNode2) & 2097152) != 0) {
                        while (node4 != null) {
                            if ((node4.getKindSet$ui() & 2097152) != 0) {
                                Modifier.Node nodeAccess$pop2 = node4;
                                MutableVector mutableVector2 = null;
                                while (nodeAccess$pop2 != null) {
                                    if (nodeAccess$pop2 instanceof IndirectPointerInputModifierNode) {
                                        if (mutableScatterSetMutableScatterSetOf == null) {
                                            mutableScatterSetMutableScatterSetOf = ScatterSetKt.mutableScatterSetOf();
                                        }
                                        mutableScatterSetMutableScatterSetOf.add(nodeAccess$pop2);
                                        z = false;
                                    } else {
                                        z = true;
                                    }
                                    if (z && (nodeAccess$pop2.getKindSet$ui() & 2097152) != 0 && (nodeAccess$pop2 instanceof DelegatingNode)) {
                                        int i2 = 0;
                                        for (Modifier.Node delegate$ui2 = ((DelegatingNode) nodeAccess$pop2).getDelegate$ui(); delegate$ui2 != null; delegate$ui2 = delegate$ui2.getChild$ui()) {
                                            if ((delegate$ui2.getKindSet$ui() & 2097152) != 0) {
                                                i2++;
                                                if (i2 == 1) {
                                                    nodeAccess$pop2 = delegate$ui2;
                                                } else {
                                                    if (mutableVector2 == null) {
                                                        mutableVector2 = new MutableVector(new Modifier.Node[16], 0);
                                                    }
                                                    if (nodeAccess$pop2 != null) {
                                                        mutableVector2.add(nodeAccess$pop2);
                                                        nodeAccess$pop2 = null;
                                                    }
                                                    mutableVector2.add(delegate$ui2);
                                                }
                                            }
                                        }
                                        if (i2 == 1) {
                                        }
                                    }
                                    nodeAccess$pop2 = DelegatableNodeKt.access$pop(mutableVector2);
                                }
                            }
                            node4 = node4.getParent$ui();
                        }
                    }
                    layoutNodeRequireLayoutNode2 = layoutNodeRequireLayoutNode2.getParent$ui();
                    node4 = (layoutNodeRequireLayoutNode2 == null || (nodes$ui = layoutNodeRequireLayoutNode2.getNodes$ui()) == null) ? null : nodes$ui.getTail$ui();
                }
                mutableScatterSet = mutableScatterSetMutableScatterSetOf;
            }
            int size = arrayList.size();
            for (int i3 = 0; i3 < size; i3++) {
                IndirectPointerInputModifierNode indirectPointerInputModifierNode = (IndirectPointerInputModifierNode) arrayList.get(i3);
                if (!(mutableScatterSet != null ? mutableScatterSet.contains(indirectPointerInputModifierNode) : false)) {
                    indirectPointerInputModifierNode.onCancelIndirectPointerInput();
                }
            }
        }
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        this.lastMatrixRecalculationAnimationTime = 0L;
        updatePositionCacheAndDispatch();
    }

    @Override // androidx.compose.ui.node.Owner
    public void onInteropViewLayoutChange(View view) {
        this.isPendingInteropViewLayoutChangeDispatch = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        Trace.beginSection("AndroidOwner:onLayout");
        try {
            this.lastMatrixRecalculationAnimationTime = 0L;
            this.measureAndLayoutDelegate.measureAndLayout(this.resendMotionEventOnLayout);
            this.onMeasureConstraints = null;
            updatePositionCacheAndDispatch();
            if (this._androidViewsHandler != null) {
                Trace.beginSection("AndroidOwner:viewLayout");
                getAndroidViewsHandler$ui().layout(0, 0, i3 - i, i4 - i2);
                Trace.endSection();
            }
        } catch (Throwable th) {
            throw th;
        } finally {
            Trace.endSection();
        }
    }

    @Override // androidx.compose.ui.node.Owner
    public void onLayoutChange(LayoutNode layoutNode) {
        this.composeAccessibilityDelegate.onLayoutChange$ui(layoutNode);
        AndroidContentCaptureManager androidContentCaptureManager = this.contentCaptureManager;
        androidContentCaptureManager.currentSemanticsNodesInvalidated = true;
        if (androidContentCaptureManager.isEnabled$ui()) {
            androidContentCaptureManager.notifySubtreeStateChangeIfNeeded();
        }
    }

    @Override // androidx.compose.ui.node.Owner
    public void onLayoutNodeDeactivated(LayoutNode layoutNode) {
        AndroidAutofillManager androidAutofillManager = this._autofillManager;
        if (androidAutofillManager != null) {
            androidAutofillManager.onLayoutNodeDeactivated$ui(layoutNode);
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        Trace.beginSection("AndroidOwner:onMeasure");
        try {
            if (!isAttachedToWindow()) {
                invalidateLayoutNodeMeasurement(getRoot());
            }
            long jM4010convertMeasureSpecI7RO_PI = m4010convertMeasureSpecI7RO_PI(i);
            long jM4010convertMeasureSpecI7RO_PI2 = m4010convertMeasureSpecI7RO_PI(i2);
            Constraints.Companion.getClass();
            long jM4502fitPrioritizingHeightZbe2FdA = Constraints.Companion.m4502fitPrioritizingHeightZbe2FdA((int) (jM4010convertMeasureSpecI7RO_PI >>> 32), (int) (jM4010convertMeasureSpecI7RO_PI & 4294967295L), (int) (jM4010convertMeasureSpecI7RO_PI2 >>> 32), (int) (4294967295L & jM4010convertMeasureSpecI7RO_PI2));
            Constraints constraints = this.onMeasureConstraints;
            if (constraints == null) {
                this.onMeasureConstraints = Constraints.m4489boximpl(jM4502fitPrioritizingHeightZbe2FdA);
                this.wasMeasuredWithMultipleConstraints = false;
            } else if (!Constraints.m4492equalsimpl0(constraints.value, jM4502fitPrioritizingHeightZbe2FdA)) {
                this.wasMeasuredWithMultipleConstraints = true;
            }
            this.measureAndLayoutDelegate.m3958updateRootConstraintsBRTryo0(jM4502fitPrioritizingHeightZbe2FdA);
            this.measureAndLayoutDelegate.measureOnly();
            setMeasuredDimension(getRoot().getWidth(), getRoot().getHeight());
            if (this._androidViewsHandler != null) {
                Trace.beginSection("AndroidOwner:androidViewMeasure");
                getAndroidViewsHandler$ui().measure(View.MeasureSpec.makeMeasureSpec(getRoot().getWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(getRoot().getHeight(), 1073741824));
                Trace.endSection();
            }
        } catch (Throwable th) {
            throw th;
        } finally {
            Trace.endSection();
        }
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public /* bridge */ /* synthetic */ void onPause(LifecycleOwner lifecycleOwner) {
        super.onPause(lifecycleOwner);
    }

    @Override // androidx.compose.ui.node.Owner
    public void onPostAttach(LayoutNode layoutNode) {
        AndroidAutofillManager androidAutofillManager = this._autofillManager;
        if (androidAutofillManager != null) {
            androidAutofillManager.onPostAttach$ui(layoutNode);
        }
    }

    @Override // androidx.compose.ui.node.Owner
    public void onPostLayoutNodeReused(LayoutNode layoutNode, int i) {
        AndroidAutofillManager androidAutofillManager = this._autofillManager;
        if (androidAutofillManager != null) {
            androidAutofillManager.onPostLayoutNodeReused$ui(layoutNode, i);
        }
    }

    @Override // androidx.compose.ui.node.Owner
    public void onPreAttach(LayoutNode layoutNode) {
        getLayoutNodes().set(layoutNode.getSemanticsId(), layoutNode);
    }

    @Override // androidx.compose.ui.node.Owner
    public void onPreLayoutNodeReused(LayoutNode layoutNode, int i) {
        getLayoutNodes().remove(i);
        getLayoutNodes().set(layoutNode.getSemanticsId(), layoutNode);
    }

    @Override // android.view.View
    public void onProvideAutofillVirtualStructure(ViewStructure viewStructure, int i) {
        if (viewStructure != null) {
            AndroidAutofillManager androidAutofillManager = this._autofillManager;
            if (androidAutofillManager != null) {
                androidAutofillManager.populateViewStructure(viewStructure);
            }
            AndroidAutofill androidAutofill = this._autofill;
            if (androidAutofill != null) {
                AndroidAutofill_androidKt.populateViewStructure(androidAutofill, viewStructure);
            }
        }
    }

    @Override // androidx.compose.ui.node.Owner
    public void onRequestMeasure(LayoutNode layoutNode, boolean z, boolean z2, boolean z3) {
        MeasureAndLayoutDelegate measureAndLayoutDelegate = this.measureAndLayoutDelegate;
        if (z) {
            if (measureAndLayoutDelegate.requestLookaheadRemeasure(layoutNode, z2) && z3) {
                scheduleMeasureAndLayout(layoutNode);
                return;
            }
            return;
        }
        if (measureAndLayoutDelegate.requestRemeasure(layoutNode, z2) && z3) {
            scheduleMeasureAndLayout(layoutNode);
        }
    }

    @Override // androidx.compose.ui.node.Owner
    public void onRequestRelayout(LayoutNode layoutNode, boolean z, boolean z2) {
        MeasureAndLayoutDelegate measureAndLayoutDelegate = this.measureAndLayoutDelegate;
        if (z) {
            if (measureAndLayoutDelegate.requestLookaheadRelayout(layoutNode, z2)) {
                scheduleMeasureAndLayout(null);
            }
        } else if (measureAndLayoutDelegate.requestRelayout(layoutNode, z2)) {
            scheduleMeasureAndLayout(null);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public android.view.PointerIcon onResolvePointerIcon(MotionEvent motionEvent, int i) {
        PointerIcon stylusHoverIcon;
        int toolType = motionEvent.getToolType(i);
        return (motionEvent.isFromSource(8194) || !motionEvent.isFromSource(16386) || !(toolType == 2 || toolType == 4) || (stylusHoverIcon = ((AndroidComposeView$pointerIconService$1) getPointerIconService()).getStylusHoverIcon()) == null) ? super.onResolvePointerIcon(motionEvent, i) : AndroidComposeViewVerificationHelperMethodsN.INSTANCE.toAndroidPointerIcon(getContext(), stylusHoverIcon);
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public void onResume(LifecycleOwner lifecycleOwner) {
        LifecycleRetainedValuesStoreOwner.RetainedValuesStoreEntry retainedValuesStoreEntry = this.lifecycleRetainedValuesStoreOwnerEntry;
        if (retainedValuesStoreEntry != null) {
            LifecycleRetainedValuesStoreOwner.FrameEndScheduler frameEndScheduler = this.frameEndScheduler;
            frameEndScheduler.getClass();
            retainedValuesStoreEntry.stopRetainingExitedValues(frameEndScheduler);
        }
    }

    @Override // android.view.View
    public final void onRtlPropertiesChanged(int i) {
        if (this.superclassInitComplete) {
            LayoutDirection layoutDirection = FocusInteropUtils_androidKt.toLayoutDirection(i);
            if (layoutDirection == null) {
                layoutDirection = LayoutDirection.Ltr;
            }
            setLayoutDirection(layoutDirection);
        }
    }

    @Override // android.view.View
    public void onScrollCaptureSearch(android.graphics.Rect rect, Point point, Consumer<ScrollCaptureTarget> consumer) {
        ScrollCapture scrollCapture = this.scrollCapture;
        if (scrollCapture != null) {
            scrollCapture.onScrollCaptureSearch(this, getSemanticsOwner(), getCoroutineContext(), consumer);
        }
    }

    @Override // android.view.ViewTreeObserver.OnScrollChangedListener
    public final void onScrollChanged() {
        updatePositionCacheAndDispatch();
    }

    public final void onSemanticsChange() {
        this.composeAccessibilityDelegate.onSemanticsChange$ui();
        this.contentCaptureManager.onSemanticsChange$ui();
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public /* bridge */ /* synthetic */ void onStart(LifecycleOwner lifecycleOwner) {
        super.onStart(lifecycleOwner);
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public void onStop(LifecycleOwner lifecycleOwner) {
        LifecycleRetainedValuesStoreOwner.RetainedValuesStoreEntry retainedValuesStoreEntry = this.lifecycleRetainedValuesStoreOwnerEntry;
        if (retainedValuesStoreEntry != null) {
            retainedValuesStoreEntry.startRetainingExitedValues();
        }
    }

    @Override // android.view.ViewTreeObserver.OnTouchModeChangeListener
    public final void onTouchModeChanged(boolean z) {
        this._inputModeManager.m3383setInputModeiuPiT84(z ? InputMode.Companion.m3381getTouchaOaMEAU() : InputMode.Companion.m3380getKeyboardaOaMEAU());
    }

    @Override // android.view.View
    public void onVirtualViewTranslationResponses(LongSparseArray<ViewTranslationResponse> longSparseArray) {
        AndroidContentCaptureManager androidContentCaptureManager = this.contentCaptureManager;
        androidContentCaptureManager.onVirtualViewTranslationResponses$ui(androidContentCaptureManager, longSparseArray);
    }

    @Override // android.view.View
    public final void onWindowFocusChanged(boolean z) {
        this.keyboardModifiersRequireUpdate = true;
        super.onWindowFocusChanged(z);
    }

    public final void recalculateWindowPosition() {
        if (this.forceUseMatrixCache) {
            return;
        }
        long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
        if (jCurrentAnimationTimeMillis != this.lastMatrixRecalculationAnimationTime) {
            this.lastMatrixRecalculationAnimationTime = jCurrentAnimationTimeMillis;
            ((CalculateMatrixToWindowApi29) this.matrixToWindow).mo4026calculateMatrixToWindowEL8BTi8(this, this.viewToWindowMatrix);
            InvertMatrixKt.m4041invertToJiSxe2E(this.viewToWindowMatrix, this.windowToViewMatrix);
            ViewParent parent = getParent();
            View view = this;
            while (parent instanceof ViewGroup) {
                view = (View) parent;
                parent = ((ViewGroup) view).getParent();
            }
            view.getLocationOnScreen(this.tmpPositionArray);
            int[] iArr = this.tmpPositionArray;
            float f = iArr[0];
            float f2 = iArr[1];
            view.getLocationInWindow(iArr);
            float f3 = this.tmpPositionArray[0];
            float f4 = f2 - r0[1];
            this.windowPosition = (Float.floatToRawIntBits(f - f3) << 32) | (Float.floatToRawIntBits(f4) & 4294967295L);
        }
    }

    public final boolean recycle$ui(OwnedLayer ownedLayer) {
        if (this.viewLayersContainer != null) {
            ViewLayer.Companion.getShouldUseDispatchDraw();
        }
        this.layerCache.push(ownedLayer);
        this.dirtyLayers.remove(ownedLayer);
        return true;
    }

    @Override // androidx.compose.ui.node.Owner
    public void registerOnEndApplyChangesListener(Function0 function0) {
        if (this.endApplyChangesListeners.contains(function0)) {
            return;
        }
        this.endApplyChangesListeners.add(function0);
    }

    @Override // androidx.compose.ui.node.Owner
    public void registerOnLayoutCompletedListener(Owner.OnLayoutCompletedListener onLayoutCompletedListener) {
        this.measureAndLayoutDelegate.registerOnLayoutCompletedListener(onLayoutCompletedListener);
        scheduleMeasureAndLayout(null);
    }

    public final void removeAndroidView(AndroidViewHolder androidViewHolder) {
        getAndroidViewsHandler$ui().removeViewInLayout(androidViewHolder);
        HashMap<LayoutNode, AndroidViewHolder> layoutNodeToHolder = getAndroidViewsHandler$ui().getLayoutNodeToHolder();
        TypeIntrinsics.asMutableMap(layoutNodeToHolder).remove(getAndroidViewsHandler$ui().getHolderToLayoutNode().remove(androidViewHolder));
        androidViewHolder.setImportantForAccessibility(0);
    }

    @Override // androidx.compose.ui.spatial.ExecuteDelayed
    public void removeDelayedExecution(Object obj) {
        Runnable runnable = obj instanceof Runnable ? (Runnable) obj : null;
        if (runnable == null) {
            return;
        }
        removeCallbacks(runnable);
    }

    @Override // androidx.compose.ui.node.Owner
    public void requestAutofill(LayoutNode layoutNode) {
        AndroidAutofillManager androidAutofillManager = this._autofillManager;
        if (androidAutofillManager != null) {
            androidAutofillManager.requestAutofill$ui(layoutNode);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean requestFocus(int i, android.graphics.Rect rect) {
        return requestFocusBypassUnfocusableComposeView(i, rect);
    }

    public final boolean requestFocusBypassUnfocusableComposeView(int i, android.graphics.Rect rect) {
        if (isFocused()) {
            return true;
        }
        FocusDirection focusDirection = FocusInteropUtils_androidKt.toFocusDirection(i);
        final int iM2760getEnterdhqQ8s = focusDirection != null ? focusDirection.value : FocusDirection.Companion.m2760getEnterdhqQ8s();
        Boolean boolMo2772focusSearchULY8qGw = getFocusOwner().mo2772focusSearchULY8qGw(iM2760getEnterdhqQ8s, rect != null ? RectHelper_androidKt.toComposeRect(rect) : null, new Function1() { // from class: androidx.compose.ui.platform.AndroidComposeView$requestFocusBypassUnfocusableComposeView$requestFocusWithPrevRect$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(((FocusTargetNode) obj).m2787requestFocus3ESFkO8(iM2760getEnterdhqQ8s));
            }
        });
        Boolean bool = Boolean.TRUE;
        if (Intrinsics.areEqual(boolMo2772focusSearchULY8qGw, bool) || Intrinsics.areEqual(getFocusOwner().mo2772focusSearchULY8qGw(iM2760getEnterdhqQ8s, null, new Function1() { // from class: androidx.compose.ui.platform.AndroidComposeView$requestFocusBypassUnfocusableComposeView$requestFocusWithoutPrevRect$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(((FocusTargetNode) obj).m2787requestFocus3ESFkO8(iM2760getEnterdhqQ8s));
            }
        }), bool)) {
            return true;
        }
        if (hasFocus() && FocusOwnerImplKt.m2778is1dFocusSearch3ESFkO8(iM2760getEnterdhqQ8s)) {
            return ((FocusOwnerImpl) getFocusOwner()).m2777resetFocus3ESFkO8(iM2760getEnterdhqQ8s);
        }
        return false;
    }

    public final boolean requestFocusCurrent(int i, android.graphics.Rect rect) {
        if (isFocused()) {
            return true;
        }
        if (getFocusOwner().getRootState().getHasFocus()) {
            return super.requestFocus(i, rect);
        }
        FocusDirection focusDirection = FocusInteropUtils_androidKt.toFocusDirection(i);
        final int iM2760getEnterdhqQ8s = focusDirection != null ? focusDirection.value : FocusDirection.Companion.m2760getEnterdhqQ8s();
        return Intrinsics.areEqual(getFocusOwner().mo2772focusSearchULY8qGw(iM2760getEnterdhqQ8s, rect != null ? RectHelper_androidKt.toComposeRect(rect) : null, new Function1() { // from class: androidx.compose.ui.platform.AndroidComposeView.requestFocusCurrent.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(((FocusTargetNode) obj).m2787requestFocus3ESFkO8(iM2760getEnterdhqQ8s));
            }
        }), Boolean.TRUE);
    }

    public final boolean requestFocusViewFocusFix(int i, android.graphics.Rect rect) {
        if (!isFocused()) {
            if (!this.processingRequestFocusForNextNonChildView) {
                FocusDirection focusDirection = FocusInteropUtils_androidKt.toFocusDirection(i);
                final int iM2760getEnterdhqQ8s = focusDirection != null ? focusDirection.value : FocusDirection.Companion.m2760getEnterdhqQ8s();
                if (!hasFocus() || !m4017moveFocusInChildren3ESFkO8(iM2760getEnterdhqQ8s)) {
                    final Ref$BooleanRef ref$BooleanRef = new Ref$BooleanRef();
                    View view = null;
                    Boolean boolMo2772focusSearchULY8qGw = getFocusOwner().mo2772focusSearchULY8qGw(iM2760getEnterdhqQ8s, rect != null ? RectHelper_androidKt.toComposeRect(rect) : null, new Function1() { // from class: androidx.compose.ui.platform.AndroidComposeView$requestFocusViewFocusFix$focusSearchResult$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            ref$BooleanRef.element = true;
                            return Boolean.valueOf(((FocusTargetNode) obj).m2787requestFocus3ESFkO8(iM2760getEnterdhqQ8s));
                        }
                    });
                    if (boolMo2772focusSearchULY8qGw != null) {
                        if (!boolMo2772focusSearchULY8qGw.booleanValue()) {
                            if (!ref$BooleanRef.element) {
                                if (rect == null || hasFocus() || !Intrinsics.areEqual(getFocusOwner().mo2772focusSearchULY8qGw(iM2760getEnterdhqQ8s, null, new Function1() { // from class: androidx.compose.ui.platform.AndroidComposeView$requestFocusViewFocusFix$altFocus$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(1);
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return Boolean.valueOf(((FocusTargetNode) obj).m2787requestFocus3ESFkO8(iM2760getEnterdhqQ8s));
                                    }
                                }), Boolean.TRUE)) {
                                    FocusFinder focusFinder = FocusFinder.getInstance();
                                    View viewFindNextFocus = this;
                                    while (true) {
                                        if (viewFindNextFocus != null) {
                                            viewFindNextFocus = focusFinder.findNextFocus((ViewGroup) getRootView(), viewFindNextFocus, i);
                                            if (viewFindNextFocus != null && !AndroidComposeView_androidKt.access$containsDescendant(this, viewFindNextFocus)) {
                                                view = viewFindNextFocus;
                                                break;
                                            }
                                        } else {
                                            break;
                                        }
                                    }
                                    if (view != null && view != this) {
                                        this.processingRequestFocusForNextNonChildView = true;
                                        boolean zRequestFocus = view.requestFocus(i);
                                        this.processingRequestFocusForNextNonChildView = false;
                                        return zRequestFocus;
                                    }
                                }
                            }
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }

    @Override // androidx.compose.ui.node.Owner
    public void requestOnPositionedCallback(LayoutNode layoutNode) {
        this.measureAndLayoutDelegate.requestOnPositionedCallback(layoutNode);
        scheduleMeasureAndLayout(null);
    }

    @Override // androidx.compose.ui.focus.PlatformFocusOwner
    /* renamed from: requestOwnerFocus-7o62pno */
    public boolean mo2801requestOwnerFocus7o62pno(FocusDirection focusDirection, Rect rect) {
        Integer numM2767toAndroidFocusDirection3ESFkO8;
        if (isFocused()) {
            return true;
        }
        return super.requestFocus((focusDirection == null || (numM2767toAndroidFocusDirection3ESFkO8 = FocusInteropUtils_androidKt.m2767toAndroidFocusDirection3ESFkO8(focusDirection.value)) == null) ? AFConstants.DEVICE_BOND_STATE_NONE : numM2767toAndroidFocusDirection3ESFkO8.intValue(), rect != null ? RectHelper_androidKt.toAndroidRect(rect) : null);
    }

    @Override // androidx.compose.ui.node.OutOfFrameExecutor
    public void schedule(Function0 function0) {
        boolean zIsEmpty = this.outOfFrameQueue.isEmpty();
        this.outOfFrameQueue.addLast(function0);
        if (zIsEmpty) {
            Handler handler = getHandler();
            if (handler != null) {
                handler.postAtFrontOfQueue(this.outOfFrameRunnable);
            } else {
                Path$$ExternalSyntheticBUOutline0.m("schedule is called when outOfFrameExecutor is not available (view is detached)");
            }
        }
    }

    public final void scheduleMeasureAndLayout(LayoutNode layoutNode) {
        LayoutNode parent$ui;
        if (isLayoutRequested() || !isAttachedToWindow()) {
            return;
        }
        if (layoutNode != null) {
            while (layoutNode != null && layoutNode.getMeasuredByParent$ui() == LayoutNode.UsageByParent.InMeasureBlock && (this.wasMeasuredWithMultipleConstraints || ((parent$ui = layoutNode.getParent$ui()) != null && !parent$ui.getHasFixedInnerContentConstraints$ui()))) {
                layoutNode = layoutNode.getParent$ui();
            }
            if (layoutNode == getRoot()) {
                requestLayout();
                return;
            }
        }
        if (getWidth() == 0 || getHeight() == 0) {
            requestLayout();
        } else {
            invalidate();
        }
    }

    /* renamed from: screenToLocal-MK-Hz9U, reason: not valid java name */
    public final long m4018screenToLocalMKHz9U(long j) {
        recalculateWindowPosition();
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j >> 32)) - Float.intBitsToFloat((int) (this.windowPosition >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j & 4294967295L)) - Float.intBitsToFloat((int) (this.windowPosition & 4294967295L));
        return Matrix.m3093mapMKHz9U(this.windowToViewMatrix, (Float.floatToRawIntBits(fIntBitsToFloat2) & 4294967295L) | (Float.floatToRawIntBits(fIntBitsToFloat) << 32));
    }

    @Override // androidx.compose.ui.platform.ViewRootForTest, androidx.compose.ui.node.RootForTest
    public boolean sendIndirectPointerEvent(IndirectPointerEvent indirectPointerEvent) {
        if (AndroidIndirectPointerEvent_androidKt.getNativeEvent(indirectPointerEvent).getActionMasked() == 3) {
            ((FocusOwnerImpl) getFocusOwner()).dispatchIndirectPointerCancel();
            return true;
        }
        this.indirectPointerNavigationGestureDetector.onIndirectPointerEvent(indirectPointerEvent, getFocusOwner().dispatchIndirectPointerEvent(indirectPointerEvent));
        return true;
    }

    @Override // androidx.compose.ui.platform.ViewRootForTest, androidx.compose.ui.node.RootForTest
    /* renamed from: sendKeyEvent-ZmokQxo */
    public boolean mo3998sendKeyEventZmokQxo(KeyEvent keyEvent) {
        return getFocusOwner().mo2770dispatchInterceptedSoftKeyboardEventZmokQxo(keyEvent) || getFocusOwner().mo2771dispatchKeyEventYhN2O0w(keyEvent, new Function0() { // from class: androidx.compose.ui.focus.FocusOwner$dispatchKeyEvent$1
            @Override // kotlin.jvm.functions.Function0
            public final /* bridge */ /* synthetic */ Object invoke() {
                return Boolean.FALSE;
            }
        });
    }

    /* renamed from: sendMotionEvent-8iAsVTc, reason: not valid java name */
    public final int m4019sendMotionEvent8iAsVTc(MotionEvent motionEvent) {
        PointerInputEventData pointerInputEventData;
        if (this.keyboardModifiersRequireUpdate) {
            this.keyboardModifiersRequireUpdate = false;
            getComposeViewContext().getWindowInfo$ui().m4047setKeyboardModifiers5xRPYO0(motionEvent.getMetaState());
        }
        PointerInputEvent pointerInputEventConvertToPointerInputEvent$ui = this.motionEventAdapter.convertToPointerInputEvent$ui(motionEvent, this);
        int actionMasked = motionEvent.getActionMasked();
        if (pointerInputEventConvertToPointerInputEvent$ui == null) {
            this.pointerInputEventProcessor.processCancel();
            return 0;
        }
        List<PointerInputEventData> pointers = pointerInputEventConvertToPointerInputEvent$ui.getPointers();
        int size = pointers.size() - 1;
        if (size >= 0) {
            while (true) {
                int i = size - 1;
                pointerInputEventData = pointers.get(size);
                if (pointerInputEventData.getDown() && (actionMasked == 0 || actionMasked == 5)) {
                    break;
                }
                if (i < 0) {
                    break;
                }
                size = i;
            }
            pointerInputEventData = null;
        } else {
            pointerInputEventData = null;
        }
        PointerInputEventData pointerInputEventData2 = pointerInputEventData;
        if (pointerInputEventData2 != null) {
            this.lastDownPointerPosition = pointerInputEventData2.m3786getPositionF1C5BW0();
        }
        int iM3790processBIzXfog = this.pointerInputEventProcessor.m3790processBIzXfog(pointerInputEventConvertToPointerInputEvent$ui, this, isInBounds(motionEvent));
        pointerInputEventConvertToPointerInputEvent$ui.setMotionEvent(null);
        if ((actionMasked != 0 && actionMasked != 5) || (iM3790processBIzXfog & 1) != 0) {
            return iM3790processBIzXfog;
        }
        this.motionEventAdapter.endStream(motionEvent.getPointerId(motionEvent.getActionIndex()));
        return iM3790processBIzXfog;
    }

    public final void sendSimulatedEvent(MotionEvent motionEvent, int i, long j, boolean z) {
        int actionMasked = motionEvent.getActionMasked();
        int actionIndex = -1;
        if (actionMasked != 1) {
            if (actionMasked == 6) {
                actionIndex = motionEvent.getActionIndex();
            }
        } else if (i != 9 && i != 10) {
            actionIndex = 0;
        }
        int pointerCount = motionEvent.getPointerCount() - (actionIndex >= 0 ? 1 : 0);
        if (pointerCount == 0) {
            return;
        }
        MotionEvent.PointerProperties[] pointerPropertiesArr = new MotionEvent.PointerProperties[pointerCount];
        for (int i2 = 0; i2 < pointerCount; i2++) {
            pointerPropertiesArr[i2] = new MotionEvent.PointerProperties();
        }
        MotionEvent.PointerCoords[] pointerCoordsArr = new MotionEvent.PointerCoords[pointerCount];
        for (int i3 = 0; i3 < pointerCount; i3++) {
            pointerCoordsArr[i3] = new MotionEvent.PointerCoords();
        }
        int i4 = 0;
        while (i4 < pointerCount) {
            int i5 = ((actionIndex < 0 || i4 < actionIndex) ? 0 : 1) + i4;
            motionEvent.getPointerProperties(i5, pointerPropertiesArr[i4]);
            MotionEvent.PointerCoords pointerCoords = pointerCoordsArr[i4];
            motionEvent.getPointerCoords(i5, pointerCoords);
            float f = pointerCoords.x;
            long jM4016localToScreenMKHz9U = m4016localToScreenMKHz9U((Float.floatToRawIntBits(pointerCoords.y) & 4294967295L) | (Float.floatToRawIntBits(f) << 32));
            pointerCoords.x = Float.intBitsToFloat((int) (jM4016localToScreenMKHz9U >> 32));
            pointerCoords.y = Float.intBitsToFloat((int) (jM4016localToScreenMKHz9U & 4294967295L));
            i4++;
        }
        MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent.getDownTime() == motionEvent.getEventTime() ? j : motionEvent.getDownTime(), j, i, pointerCount, pointerPropertiesArr, pointerCoordsArr, motionEvent.getMetaState(), z ? 0 : motionEvent.getButtonState(), motionEvent.getXPrecision(), motionEvent.getYPrecision(), motionEvent.getDeviceId(), motionEvent.getEdgeFlags(), motionEvent.getSource(), motionEvent.getFlags());
        PointerInputEvent pointerInputEventConvertToPointerInputEvent$ui = this.motionEventAdapter.convertToPointerInputEvent$ui(motionEventObtain, this);
        pointerInputEventConvertToPointerInputEvent$ui.getClass();
        this.pointerInputEventProcessor.m3790processBIzXfog(pointerInputEventConvertToPointerInputEvent$ui, this, true);
        motionEventObtain.recycle();
    }

    @Override // androidx.compose.ui.platform.ViewRootForTest, androidx.compose.ui.node.RootForTest
    public void setAccessibilityEventBatchIntervalMillis(long j) {
        this.composeAccessibilityDelegate.setSendRecurringAccessibilityEventsIntervalMillis$ui(j);
    }

    public final void setComposeViewContext(ComposeViewContext composeViewContext) {
        if (!(getCoroutineContext() == composeViewContext.getCompositionContext$ui().getEffectCoroutineContext() || getRoot().getChildren$ui().isEmpty())) {
            InlineClassHelperKt.throwIllegalArgumentException("Changing ComposeViewContext cannot change the coroutine context without disposing of the composition first.");
        }
        Snapshot.Companion companion = Snapshot.Companion;
        Snapshot currentThreadSnapshot = companion.getCurrentThreadSnapshot();
        Function1 readObserver = currentThreadSnapshot != null ? currentThreadSnapshot.getReadObserver() : null;
        Snapshot snapshotMakeCurrentNonObservable = companion.makeCurrentNonObservable(currentThreadSnapshot);
        try {
            ComposeViewContext composeViewContext2 = get_composeViewContext();
            if (composeViewContext != composeViewContext2) {
                if (isAttachedToWindow()) {
                    composeViewContext2.decrementViewCount$ui();
                    composeViewContext.incrementViewCount$ui();
                }
                set_composeViewContext(composeViewContext);
                setCoroutineContext(composeViewContext.getCompositionContext$ui().getEffectCoroutineContext());
            }
        } finally {
            companion.restoreNonObservable(currentThreadSnapshot, snapshotMakeCurrentNonObservable, readObserver);
        }
    }

    public final void setComposeViewContextIncrementedDuringInit$ui(boolean z) {
        this.composeViewContextIncrementedDuringInit = z;
    }

    public final void setConfiguration(Configuration configuration) {
        this.configuration$delegate.setValue(configuration);
    }

    public final void setContentCaptureManager$ui(AndroidContentCaptureManager androidContentCaptureManager) {
        this.contentCaptureManager = androidContentCaptureManager;
    }

    public void setCoroutineContext(CoroutineContext coroutineContext) {
        this.coroutineContext = coroutineContext;
    }

    public final void setFrameEndScheduler$ui(LifecycleRetainedValuesStoreOwner.FrameEndScheduler frameEndScheduler) {
        this.frameEndScheduler = frameEndScheduler;
    }

    public final void setLastMatrixRecalculationAnimationTime$ui(long j) {
        this.lastMatrixRecalculationAnimationTime = j;
    }

    public final void setOnReadyForComposition(Function1 function1) {
        getDerivedIsAttached();
        if (isAttachedToWindow() || this.composeViewContextIncrementedDuringInit) {
            function1.invoke(getComposeViewContext());
        } else {
            this.onReadyForComposition = function1;
        }
    }

    /* renamed from: setPrimaryDirectionalMotionAxisOverride-r2epLt8$ui, reason: not valid java name */
    public final void m4020setPrimaryDirectionalMotionAxisOverrider2epLt8$ui(IndirectPointerEventPrimaryDirectionalMotionAxis indirectPointerEventPrimaryDirectionalMotionAxis) {
        this.primaryDirectionalMotionAxisOverride = indirectPointerEventPrimaryDirectionalMotionAxis;
    }

    @Override // androidx.compose.ui.node.Owner
    public void setShowLayoutBounds(boolean z) {
    }

    @Override // androidx.compose.ui.platform.ViewRootForTest, androidx.compose.ui.node.RootForTest
    public void setUncaughtExceptionHandler(RootForTest.UncaughtExceptionHandler uncaughtExceptionHandler) {
        this.measureAndLayoutDelegate.setUncaughtExceptionHandler$ui(uncaughtExceptionHandler);
    }

    public final void setUncaughtExceptionHandler$ui(RootForTest.UncaughtExceptionHandler uncaughtExceptionHandler) {
    }

    @Override // android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // androidx.compose.ui.node.Owner
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object textInputSession(kotlin.jvm.functions.Function2 r6, kotlin.coroutines.Continuation r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof androidx.compose.ui.platform.AndroidComposeView.C11071
            if (r0 == 0) goto L13
            r0 = r7
            androidx.compose.ui.platform.AndroidComposeView$textInputSession$1 r0 = (androidx.compose.ui.platform.AndroidComposeView.C11071) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            androidx.compose.ui.platform.AndroidComposeView$textInputSession$1 r0 = new androidx.compose.ui.platform.AndroidComposeView$textInputSession$1
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L30
            if (r2 == r4) goto L2c
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r5)
            return r3
        L2c:
            kotlin.ResultKt.throwOnFailure(r7)
            goto L43
        L30:
            kotlin.ResultKt.throwOnFailure(r7)
            java.util.concurrent.atomic.AtomicReference<androidx.compose.ui.SessionMutex$Session> r7 = r5.textInputSessionMutex
            androidx.compose.ui.platform.AndroidComposeView$textInputSession$2 r2 = new androidx.compose.ui.platform.AndroidComposeView$textInputSession$2
            r2.<init>()
            r0.label = r4
            java.lang.Object r5 = androidx.compose.ui.SessionMutex.m2721withSessionCancellingPreviousimpl(r7, r2, r6, r0)
            if (r5 != r1) goto L43
            return r1
        L43:
            kotlin.text.Regex$$ExternalSyntheticBUOutline0.m$1()
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.platform.AndroidComposeView.textInputSession(kotlin.jvm.functions.Function2, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void updatePositionCacheAndDispatch() {
        getLocationOnScreen(this.tmpPositionArray);
        long j = this.globalPosition;
        int i = (int) (j >> 32);
        int i2 = (int) (j & 4294967295L);
        int[] iArr = this.tmpPositionArray;
        boolean z = false;
        z = false;
        z = false;
        int i3 = iArr[0];
        if (i != i3 || i2 != iArr[1] || this.lastMatrixRecalculationAnimationTime < 0) {
            this.globalPosition = (iArr[1] & 4294967295L) | (i3 << 32);
            if (i != Integer.MAX_VALUE && i2 != Integer.MAX_VALUE) {
                MutableVector mutableVector = getRoot().get_children$ui();
                Object[] objArr = mutableVector.content;
                int size = mutableVector.getSize();
                for (int i4 = 0; i4 < size; i4++) {
                    ((LayoutNode) objArr[i4]).getMeasurePassDelegate$ui().requestLayoutIfCoordinatesAreUsedAndNotifyChildren();
                }
                z = true;
            }
        }
        recalculateWindowPosition();
        View rootView = this._rootView;
        if (rootView == null) {
            rootView = getRootView();
            this._rootView = rootView;
        }
        getRectManager().m4096updateOffsetsgTq6Wqs(this.globalPosition, IntOffsetKt.m4556roundk4lQ0M(this.windowPosition), this.viewToWindowMatrix, rootView.getWidth(), rootView.getHeight());
        this.measureAndLayoutDelegate.dispatchOnPositionedCallbacks(z);
        getRectManager().dispatchCallbacks();
    }

    public final void voteFrameRate(float f) {
        if (f > 0.0f) {
            if (Float.isNaN(this.currentFrameRate) || f > this.currentFrameRate) {
                this.currentFrameRate = f;
                return;
            }
            return;
        }
        if (f < 0.0f) {
            if (Float.isNaN(this.currentFrameRateCategory) || f < this.currentFrameRateCategory) {
                this.currentFrameRateCategory = f;
            }
        }
    }

    @Override // androidx.compose.ui.node.Owner
    public AndroidAccessibilityManager getAccessibilityManager() {
        return this.accessibilityManager;
    }

    @Override // androidx.compose.ui.node.Owner
    public AndroidClipboard getClipboard() {
        return this.clipboard;
    }

    @Override // androidx.compose.ui.node.Owner
    public AndroidClipboardManager getClipboardManager() {
        return this.clipboardManager;
    }

    @Override // androidx.compose.ui.node.Owner
    public AndroidDragAndDropManager getDragAndDropManager() {
        return this.dragAndDropManager;
    }

    @Override // androidx.compose.ui.node.Owner
    public MutableIntObjectMap getLayoutNodes() {
        return this.layoutNodes;
    }

    @Override // android.view.ViewGroup
    public void addView(View view) {
        addView(view, -1);
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i, int i2) {
        ViewGroup.LayoutParams layoutParamsGenerateDefaultLayoutParams = generateDefaultLayoutParams();
        layoutParamsGenerateDefaultLayoutParams.width = i;
        layoutParamsGenerateDefaultLayoutParams.height = i2;
        addView(view, -1, layoutParamsGenerateDefaultLayoutParams);
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public void addView(View view, ViewGroup.LayoutParams layoutParams) {
        addView(view, -1, layoutParams);
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        addViewInLayout(view, i, layoutParams, true);
    }

    public final void recalculateWindowPosition(MotionEvent motionEvent) {
        this.lastMatrixRecalculationAnimationTime = AnimationUtils.currentAnimationTimeMillis();
        ((CalculateMatrixToWindowApi29) this.matrixToWindow).mo4026calculateMatrixToWindowEL8BTi8(this, this.viewToWindowMatrix);
        InvertMatrixKt.m4041invertToJiSxe2E(this.viewToWindowMatrix, this.windowToViewMatrix);
        float[] fArr = this.viewToWindowMatrix;
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        long jM3093mapMKHz9U = Matrix.m3093mapMKHz9U(fArr, (Float.floatToRawIntBits(y) & 4294967295L) | (Float.floatToRawIntBits(x) << 32));
        float rawX = motionEvent.getRawX() - Float.intBitsToFloat((int) (jM3093mapMKHz9U >> 32));
        float rawY = motionEvent.getRawY() - Float.intBitsToFloat((int) (jM3093mapMKHz9U & 4294967295L));
        this.windowPosition = (Float.floatToRawIntBits(rawX) << 32) | (Float.floatToRawIntBits(rawY) & 4294967295L);
    }

    @Override // android.view.View
    public void onFocusChanged(boolean z, int i, android.graphics.Rect rect) {
        super.onFocusChanged(z, i, rect);
        if (z || hasFocus()) {
            return;
        }
        ((FocusOwnerImpl) getFocusOwner()).releaseFocus();
    }
}
