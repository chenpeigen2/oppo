package com.android.systemui.bluetooth.qsdialog;

import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.recyclerview.widget.AsyncListDiffer;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.android.internal.logging.UiEventLogger;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.android.systemui.R;
import com.android.systemui.animation.ActivityTransitionAnimator;
import com.android.systemui.animation.DialogTransitionAnimator;
import com.android.systemui.bluetooth.ui.viewModel.BluetoothDetailsContentViewModel;
import com.android.systemui.plugins.ActivityStarter;
import com.android.systemui.statusbar.phone.SystemUIDialog;
import com.android.systemui.util.ListenerSet;
import com.android.systemui.util.time.SystemClock;
import com.android.systemui.util.time.SystemClockImpl;
import io.grpc.Status$$ExternalSyntheticBUOutline0;
import java.lang.invoke.VarHandle;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class BluetoothDetailsContentManager implements BluetoothTileDialogCallback {
    public static final String ACTION_AUDIO_SHARING = "com.android.settings.BLUETOOTH_AUDIO_SHARING_SETTINGS";
    public static final String ACTION_BLUETOOTH_DEVICE_DETAILS = "com.android.settings.BLUETOOTH_DEVICE_DETAIL_SETTINGS";
    public static final String ACTION_PAIR_NEW_DEVICE = "android.settings.BLUETOOTH_PAIRING_SETTINGS";
    public static final String ACTION_PREVIOUSLY_CONNECTED_DEVICE = "com.android.settings.PREVIOUSLY_CONNECTED_DEVICE";
    public static final String CONTENT_HEIGHT_PREF_KEY = "BluetoothTileDialogContentHeight";
    public static final Companion Companion = new Companion();
    private static final String EXTRA_SHOW_FRAGMENT_ARGUMENTS = ":settings:show_fragment_args";
    private final ActivityStarter activityStarter;
    public Button audioSharingButton;
    public CompoundButton autoOnToggle;
    public TextView autoOnToggleInfoTextView;
    public View autoOnToggleLayout;
    private View autoOnToggleRow;
    public CompoundButton bluetoothToggle;
    private View bluetoothToggleLayout;
    public final int cachedContentHeight;
    public View contentView;
    public CoroutineScope coroutineScope;
    public RecyclerView deviceListView;
    private final DialogTransitionAnimator dialogTransitionAnimator;
    private Button doneButton;
    private final Function0 doneButtonCallback;
    private Drawable entryBackgroundActive;
    private Drawable entryBackgroundActiveEnd;
    private Drawable entryBackgroundActiveMiddle;
    private Drawable entryBackgroundActiveStart;
    private Drawable entryBackgroundInactive;
    private Drawable entryBackgroundInactiveEnd;
    private Drawable entryBackgroundInactiveMiddle;
    private Drawable entryBackgroundInactiveStart;
    private final BluetoothDetailsContentViewModel.UiProperties initialUiProperties;
    public final boolean isInDialog;
    private final BluetoothTileDialogLogger logger;
    private final CoroutineDispatcher mainDispatcher;
    public View pairNewDeviceButton;
    public ProgressBar progressBarAnimation;
    public View progressBarBackground;
    public View scrollViewContent;
    public View seeAllButton;
    public boolean showSeeAll;
    private TextView subtitleTextView;
    private final SystemClock systemClock;
    private TextView titleTextView;
    private final UiEventLogger uiEventLogger;
    private final MutableStateFlow mutableBluetoothStateToggle = StateFlowKt.MutableStateFlow(null);
    private final MutableStateFlow mutableBluetoothAutoOnToggle = StateFlowKt.MutableStateFlow(null);
    private final MutableStateFlow mutableDeviceItemClick = StateFlowKt.MutableStateFlow(null);
    private final MutableStateFlow mutableContentHeight = StateFlowKt.MutableStateFlow(null);
    private final Adapter deviceItemAdapter = new Adapter();
    public long lastUiUpdateMs = -1;
    public int lastItemRow = -1;
    public int lastConnectedDeviceIndex = -1;
    private final ListenerSet listeners = new ListenerSet();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Adapter extends RecyclerView.Adapter {
        private final AsyncListDiffer asyncListDiffer;
        private final BluetoothDetailsContentManager$Adapter$diffUtilCallback$1 diffUtilCallback;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class DeviceItemViewHolder extends RecyclerView.ViewHolder {
            private final ImageView actionIcon;
            private final View actionIconView;
            private final View container;
            private final View divider;
            private final ImageView iconView;
            private final TextView nameView;
            private final TextView summaryView;

            public DeviceItemViewHolder(View view) {
                super(view);
                this.container = view.requireViewById(R.id.bluetooth_device_row);
                this.nameView = (TextView) view.requireViewById(R.id.bluetooth_device_name);
                this.summaryView = (TextView) view.requireViewById(R.id.bluetooth_device_summary);
                this.iconView = (ImageView) view.requireViewById(R.id.bluetooth_device_icon);
                this.actionIcon = (ImageView) view.requireViewById(R.id.gear_icon_image);
                this.actionIconView = view.requireViewById(R.id.gear_icon);
                this.divider = view.requireViewById(R.id.divider);
            }

            public final void bind$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core(DeviceItem deviceItem) {
                int color;
                Adapter adapter = Adapter.this;
                BluetoothDetailsContentManager bluetoothDetailsContentManager = BluetoothDetailsContentManager.this;
                BluetoothDetailsContentManager bluetoothDetailsContentManager2 = BluetoothDetailsContentManager.this;
                int i = 0;
                int i2 = 1;
                boolean z = deviceItem.isActive || deviceItem.getType() == DeviceItemType.CONNECTED_BLUETOOTH_DEVICE;
                View view = this.container;
                view.setEnabled(deviceItem.isEnabled);
                boolean z2 = bluetoothDetailsContentManager2.isInDialog;
                if (z2) {
                    Integer background = deviceItem.getBackground();
                    view.setBackground(background != null ? view.getContext().getDrawable(background.intValue()) : null);
                } else {
                    view.setBackground(null);
                }
                BluetoothDetailsContentManager$Adapter$DeviceItemViewHolder$bind$2 bluetoothDetailsContentManager$Adapter$DeviceItemViewHolder$bind$2 = new BluetoothDetailsContentManager$Adapter$DeviceItemViewHolder$bind$2(i2);
                bluetoothDetailsContentManager$Adapter$DeviceItemViewHolder$bind$2.this$0 = bluetoothDetailsContentManager2;
                bluetoothDetailsContentManager$Adapter$DeviceItemViewHolder$bind$2.$item = deviceItem;
                VarHandle.storeStoreFence();
                view.setOnClickListener(bluetoothDetailsContentManager$Adapter$DeviceItemViewHolder$bind$2);
                int i3 = android.R.color.primary_text_holo_light;
                if (z2) {
                    Context context = view.getContext();
                    if (deviceItem.isActive) {
                        i3 = 17171138;
                    }
                    color = context.getColor(i3);
                } else {
                    Context context2 = view.getContext();
                    if (z) {
                        i3 = 17171138;
                    }
                    color = context2.getColor(i3);
                }
                ImageView imageView = this.iconView;
                Pair<Drawable, String> iconWithDescription = deviceItem.getIconWithDescription();
                if (iconWithDescription != null) {
                    imageView.setImageDrawable(iconWithDescription.getFirst());
                    imageView.setContentDescription(iconWithDescription.getSecond());
                }
                this.actionIcon.setImageResource(deviceItem.getActionIconRes());
                Drawable drawable = this.actionIcon.getDrawable();
                if (drawable != null) {
                    drawable.setTint(color);
                }
                this.actionIconView.setContentDescription(view.getResources().getString(deviceItem.getActionIconAccessibilityLabelRes(), deviceItem.getDeviceName()));
                this.divider.setBackgroundColor(color);
                TextView textView = this.nameView;
                if (z2) {
                    boolean z3 = deviceItem.isActive;
                    int i4 = R.style.TextAppearance_BluetoothTileDialog;
                    textView.setTextAppearance(z3 ? 2132018717 : 2132018716);
                    TextView textView2 = this.summaryView;
                    if (deviceItem.isActive) {
                        i4 = 2132018717;
                    }
                    textView2.setTextAppearance(i4);
                } else {
                    textView.setTextAppearance(z ? R.style.TextAppearance_TileDetailsEntryTitle_Active : R.style.TextAppearance_TileDetailsEntryTitle);
                    this.summaryView.setTextAppearance(z ? R.style.TextAppearance_TileDetailsEntrySubTitle_Active : R.style.TextAppearance_TileDetailsEntrySubTitle);
                }
                view.setAccessibilityDelegate(new BluetoothDetailsContentManager$bind$4$2(deviceItem, 1));
                this.nameView.setText(deviceItem.getDeviceName());
                this.summaryView.setText(deviceItem.getConnectionSummary());
                this.summaryView.setSelected(true);
                View view2 = this.actionIconView;
                BluetoothDetailsContentManager$Adapter$DeviceItemViewHolder$bind$2 bluetoothDetailsContentManager$Adapter$DeviceItemViewHolder$bind$22 = new BluetoothDetailsContentManager$Adapter$DeviceItemViewHolder$bind$2(i);
                bluetoothDetailsContentManager$Adapter$DeviceItemViewHolder$bind$22.this$0 = bluetoothDetailsContentManager2;
                bluetoothDetailsContentManager$Adapter$DeviceItemViewHolder$bind$22.$item = deviceItem;
                VarHandle.storeStoreFence();
                view2.setOnClickListener(bluetoothDetailsContentManager$Adapter$DeviceItemViewHolder$bind$22);
            }
        }

        public Adapter() {
            BluetoothDetailsContentManager$Adapter$diffUtilCallback$1 bluetoothDetailsContentManager$Adapter$diffUtilCallback$1 = new BluetoothDetailsContentManager$Adapter$diffUtilCallback$1();
            bluetoothDetailsContentManager$Adapter$diffUtilCallback$1.this$0 = BluetoothDetailsContentManager.this;
            VarHandle.storeStoreFence();
            this.diffUtilCallback = bluetoothDetailsContentManager$Adapter$diffUtilCallback$1;
            this.asyncListDiffer = new AsyncListDiffer(this, bluetoothDetailsContentManager$Adapter$diffUtilCallback$1);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public int getItemCount() {
            return this.asyncListDiffer.getCurrentList().size();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public void onBindViewHolder(DeviceItemViewHolder deviceItemViewHolder, int i) {
            DeviceItem deviceItem = (DeviceItem) this.asyncListDiffer.getCurrentList().get(i);
            deviceItem.getClass();
            deviceItemViewHolder.bind$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core(deviceItem);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public DeviceItemViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) throws Resources.NotFoundException {
            View viewM = OplusLockIconView$$ExternalSyntheticOutline0.m(viewGroup, R.layout.bluetooth_device_item, viewGroup, false);
            if (!BluetoothDetailsContentManager.this.isInDialog) {
                viewM.getClass();
                int dimensionPixelSize = viewM.getResources().getDimensionPixelSize(R.dimen.tile_details_entry_start_padding);
                ViewGroup viewGroup2 = (ViewGroup) viewM.findViewById(R.id.bluetooth_device_row);
                ViewGroup.LayoutParams layoutParams = viewGroup2.getLayoutParams();
                layoutParams.height = viewGroup2.getResources().getDimensionPixelSize(R.dimen.tile_details_entry_height);
                viewGroup2.setLayoutParams(layoutParams);
                viewGroup2.setPadding(dimensionPixelSize, viewGroup2.getPaddingTop(), viewGroup2.getPaddingEnd(), viewGroup2.getPaddingBottom());
                ImageView imageView = (ImageView) viewM.findViewById(R.id.bluetooth_device_icon);
                int dimensionPixelSize2 = imageView.getResources().getDimensionPixelSize(R.dimen.tile_details_entry_icon_size);
                ViewGroup.LayoutParams layoutParams2 = imageView.getLayoutParams();
                layoutParams2.width = dimensionPixelSize2;
                layoutParams2.height = dimensionPixelSize2;
                imageView.setLayoutParams(layoutParams2);
                TextView textView = (TextView) viewM.findViewById(R.id.bluetooth_device_name);
                textView.setPadding(dimensionPixelSize, textView.getResources().getDimensionPixelSize(R.dimen.tile_details_entry_title_top_paddings), textView.getPaddingEnd(), textView.getPaddingBottom());
                textView.setTextAppearance(R.style.TextAppearance_TileDetailsEntryTitle);
                TextView textView2 = (TextView) viewM.findViewById(R.id.bluetooth_device_summary);
                textView2.setPadding(dimensionPixelSize, textView2.getPaddingTop(), textView2.getPaddingEnd(), textView2.getResources().getDimensionPixelSize(R.dimen.tile_details_entry_subtitle_bottom_paddings));
                textView2.setTextAppearance(R.style.TextAppearance_TileDetailsEntrySubTitle);
            }
            viewM.getClass();
            return new DeviceItemViewHolder(viewM);
        }

        public final void refreshDeviceItemList$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core(List<DeviceItem> list, Function0 function0) {
            AsyncListDiffer asyncListDiffer = this.asyncListDiffer;
            BluetoothDetailsContentManager$sam$java_lang_Runnable$0 bluetoothDetailsContentManager$sam$java_lang_Runnable$0 = new BluetoothDetailsContentManager$sam$java_lang_Runnable$0();
            bluetoothDetailsContentManager$sam$java_lang_Runnable$0.function = function0;
            VarHandle.storeStoreFence();
            asyncListDiffer.submitList(list, bluetoothDetailsContentManager$sam$java_lang_Runnable$0);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public interface Factory {
        BluetoothDetailsContentManager create(BluetoothDetailsContentViewModel.UiProperties uiProperties, int i, boolean z, Function0 function0);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface Listener {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.bluetooth.qsdialog.BluetoothDetailsContentManager$animateProgressBar$2, reason: invalid class name */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        final /* synthetic */ boolean $animate;
        int label;
        final /* synthetic */ BluetoothDetailsContentManager this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(boolean z, BluetoothDetailsContentManager bluetoothDetailsContentManager, Continuation continuation) {
            super(2, continuation);
            this.$animate = z;
            this.this$0 = bluetoothDetailsContentManager;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass2(this.$animate, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                if (this.$animate) {
                    BluetoothDetailsContentManager bluetoothDetailsContentManager = this.this$0;
                    ProgressBar progressBar = bluetoothDetailsContentManager.progressBarAnimation;
                    if (progressBar == null) {
                        progressBar = null;
                    }
                    if (progressBar.getVisibility() != 0) {
                        ProgressBar progressBar2 = bluetoothDetailsContentManager.progressBarAnimation;
                        if (progressBar2 == null) {
                            progressBar2 = null;
                        }
                        progressBar2.setVisibility(0);
                        if (bluetoothDetailsContentManager.isInDialog) {
                            View view = bluetoothDetailsContentManager.progressBarBackground;
                            (view != null ? view : null).setVisibility(4);
                        }
                    }
                    return Unit.INSTANCE;
                }
                this.label = 1;
                if (DelayKt.delay(1500L, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
            }
            BluetoothDetailsContentManager bluetoothDetailsContentManager2 = this.this$0;
            ProgressBar progressBar3 = bluetoothDetailsContentManager2.progressBarAnimation;
            if (progressBar3 == null) {
                progressBar3 = null;
            }
            if (progressBar3.getVisibility() != 4) {
                ProgressBar progressBar4 = bluetoothDetailsContentManager2.progressBarAnimation;
                if (progressBar4 == null) {
                    progressBar4 = null;
                }
                progressBar4.setVisibility(4);
                if (bluetoothDetailsContentManager2.isInDialog) {
                    View view2 = bluetoothDetailsContentManager2.progressBarBackground;
                    (view2 != null ? view2 : null).setVisibility(0);
                }
            }
            return Unit.INSTANCE;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.bluetooth.qsdialog.BluetoothDetailsContentManager$bind$1, reason: invalid class name */
    public final class AnonymousClass1 implements View.OnClickListener {
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ BluetoothDetailsContentManager this$0;

        public /* synthetic */ AnonymousClass1(int i) {
            this.$r8$classId = i;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            switch (this.$r8$classId) {
                case 0:
                    this.this$0.doneButtonCallback.invoke();
                    break;
                case 1:
                    BluetoothDetailsContentManager bluetoothDetailsContentManager = this.this$0;
                    view.getClass();
                    bluetoothDetailsContentManager.onSeeAllClicked(view);
                    break;
                case 2:
                    BluetoothDetailsContentManager bluetoothDetailsContentManager2 = this.this$0;
                    view.getClass();
                    bluetoothDetailsContentManager2.onPairNewDeviceClicked(view);
                    break;
                case 3:
                    BluetoothDetailsContentManager bluetoothDetailsContentManager3 = this.this$0;
                    view.getClass();
                    bluetoothDetailsContentManager3.onAudioSharingButtonClicked(view);
                    break;
                case 4:
                    CompoundButton compoundButton = this.this$0.bluetoothToggle;
                    (compoundButton != null ? compoundButton : null).toggle();
                    break;
                default:
                    CompoundButton compoundButton2 = this.this$0.autoOnToggle;
                    (compoundButton2 != null ? compoundButton2 : null).toggle();
                    break;
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.bluetooth.qsdialog.BluetoothDetailsContentManager$onDeviceItemUpdated$2, reason: invalid class name and case insensitive filesystem */
    final class C12402 extends SuspendLambda implements Function2 {
        final /* synthetic */ List<DeviceItem> $deviceItem;
        final /* synthetic */ boolean $showPairNewDevice;
        final /* synthetic */ boolean $showSeeAll;
        int I$0;
        long J$0;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12402(List list, boolean z, boolean z2, Continuation continuation) {
            super(2, continuation);
            this.$deviceItem = list;
            this.$showSeeAll = z;
            this.$showPairNewDevice = z2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            C12402 c12402 = BluetoothDetailsContentManager.this.new C12402(this.$deviceItem, this.$showSeeAll, this.$showPairNewDevice, continuation);
            c12402.L$0 = obj;
            return c12402;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C12402) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Removed duplicated region for block: B:19:0x006a  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r11) {
            /*
                r10 = this;
                java.lang.Object r0 = r10.L$0
                kotlinx.coroutines.CoroutineScope r0 = (kotlinx.coroutines.CoroutineScope) r0
                java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r2 = r10.label
                r3 = 1
                if (r2 == 0) goto L1e
                if (r2 != r3) goto L17
                int r1 = r10.I$0
                long r2 = r10.J$0
                kotlin.ResultKt.throwOnFailure(r11)
                goto L62
            L17:
                java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
                okio.Path$$ExternalSyntheticBUOutline0.m$1(r10)
                r10 = 0
                return r10
            L1e:
                kotlin.ResultKt.throwOnFailure(r11)
                com.android.systemui.bluetooth.qsdialog.BluetoothDetailsContentManager r11 = com.android.systemui.bluetooth.qsdialog.BluetoothDetailsContentManager.this
                com.android.systemui.util.time.SystemClock r11 = com.android.systemui.bluetooth.qsdialog.BluetoothDetailsContentManager.access$getSystemClock$p(r11)
                com.android.systemui.util.time.SystemClockImpl r11 = (com.android.systemui.util.time.SystemClockImpl) r11
                r11.getClass()
                long r4 = android.os.SystemClock.elapsedRealtime()
                java.util.List<com.android.systemui.bluetooth.qsdialog.DeviceItem> r11 = r10.$deviceItem
                int r11 = r11.size()
                com.android.systemui.bluetooth.qsdialog.BluetoothDetailsContentManager$Companion r2 = com.android.systemui.bluetooth.qsdialog.BluetoothDetailsContentManager.Companion
                boolean r6 = r10.$showSeeAll
                r2.getClass()
                int r11 = r11 + r6
                boolean r2 = r10.$showPairNewDevice
                int r11 = r11 + r2
                com.android.systemui.bluetooth.qsdialog.BluetoothDetailsContentManager r2 = com.android.systemui.bluetooth.qsdialog.BluetoothDetailsContentManager.this
                int r6 = r2.lastItemRow
                if (r11 == r6) goto L64
                r7 = -1
                if (r6 == r7) goto L64
                long r6 = r2.lastUiUpdateMs
                long r6 = r4 - r6
                r8 = 800(0x320, double:3.953E-321)
                long r8 = r8 - r6
                r10.L$0 = r0
                r10.J$0 = r4
                r10.I$0 = r11
                r10.label = r3
                java.lang.Object r2 = kotlinx.coroutines.DelayKt.delay(r8, r10)
                if (r2 != r1) goto L60
                return r1
            L60:
                r1 = r11
                r2 = r4
            L62:
                r11 = r1
                r4 = r2
            L64:
                boolean r0 = kotlinx.coroutines.CoroutineScopeKt.isActive(r0)
                if (r0 == 0) goto L8f
                com.android.systemui.bluetooth.qsdialog.BluetoothDetailsContentManager r0 = com.android.systemui.bluetooth.qsdialog.BluetoothDetailsContentManager.this
                com.android.systemui.bluetooth.qsdialog.BluetoothDetailsContentManager$Adapter r0 = com.android.systemui.bluetooth.qsdialog.BluetoothDetailsContentManager.access$getDeviceItemAdapter$p(r0)
                java.util.List<com.android.systemui.bluetooth.qsdialog.DeviceItem> r1 = r10.$deviceItem
                com.android.systemui.bluetooth.qsdialog.BluetoothDetailsContentManager r2 = com.android.systemui.bluetooth.qsdialog.BluetoothDetailsContentManager.this
                boolean r3 = r10.$showSeeAll
                boolean r10 = r10.$showPairNewDevice
                com.android.systemui.bluetooth.qsdialog.BluetoothDetailsContentManager$onDeviceItemUpdated$2$$ExternalSyntheticLambda0 r6 = new com.android.systemui.bluetooth.qsdialog.BluetoothDetailsContentManager$onDeviceItemUpdated$2$$ExternalSyntheticLambda0
                r6.<init>()
                r6.f$0 = r2
                r6.f$1 = r3
                r6.f$2 = r10
                r6.f$3 = r11
                r6.f$4 = r1
                r6.f$5 = r4
                java.lang.invoke.VarHandle.storeStoreFence()
                r0.refreshDeviceItemList$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core(r1, r6)
            L8f:
                kotlin.Unit r10 = kotlin.Unit.INSTANCE
                return r10
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.bluetooth.qsdialog.BluetoothDetailsContentManager.C12402.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public BluetoothDetailsContentManager(BluetoothDetailsContentViewModel.UiProperties uiProperties, int i, boolean z, Function0 function0, CoroutineDispatcher coroutineDispatcher, SystemClock systemClock, UiEventLogger uiEventLogger, BluetoothTileDialogLogger bluetoothTileDialogLogger, DialogTransitionAnimator dialogTransitionAnimator, ActivityStarter activityStarter) {
        this.initialUiProperties = uiProperties;
        this.cachedContentHeight = i;
        this.isInDialog = z;
        this.doneButtonCallback = function0;
        this.mainDispatcher = coroutineDispatcher;
        this.systemClock = systemClock;
        this.uiEventLogger = uiEventLogger;
        this.logger = bluetoothTileDialogLogger;
        this.dialogTransitionAnimator = dialogTransitionAnimator;
        this.activityStarter = activityStarter;
    }

    public static /* synthetic */ void getBluetoothAutoOnToggle$annotations() {
    }

    public static /* synthetic */ void getBluetoothStateToggle$annotations() {
    }

    public static /* synthetic */ void getContentHeight$annotations() {
    }

    public static /* synthetic */ void getDeviceItemClick$annotations() {
    }

    public final void addListener(Listener listener) {
        this.listeners.addIfAbsent(listener);
    }

    public final Object animateProgressBar(boolean z, Continuation continuation) {
        Object objWithContext = BuildersKt.withContext(this.mainDispatcher, new AnonymousClass2(z, this, null), continuation);
        return objWithContext == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithContext : Unit.INSTANCE;
    }

    public final void bind(View view, SystemUIDialog systemUIDialog, CoroutineScope coroutineScope, BluetoothDetailsContentViewModel.DetailsUIState detailsUIState) {
        this.contentView = view;
        this.coroutineScope = coroutineScope;
        this.bluetoothToggle = (CompoundButton) view.requireViewById(R.id.bluetooth_toggle);
        this.seeAllButton = view.requireViewById(R.id.see_all_button);
        this.pairNewDeviceButton = view.requireViewById(R.id.pair_new_device_button);
        this.deviceListView = (RecyclerView) view.requireViewById(R.id.device_list);
        this.autoOnToggle = (CompoundButton) view.requireViewById(R.id.bluetooth_auto_on_toggle);
        this.autoOnToggleLayout = view.requireViewById(R.id.bluetooth_auto_on_toggle_layout);
        this.autoOnToggleInfoTextView = (TextView) view.requireViewById(R.id.bluetooth_auto_on_toggle_info_text);
        this.audioSharingButton = (Button) view.requireViewById(R.id.audio_sharing_button);
        this.progressBarAnimation = (ProgressBar) view.requireViewById(R.id.bluetooth_tile_dialog_progress_animation);
        this.scrollViewContent = view.requireViewById(R.id.scroll_view);
        boolean z = this.isInDialog;
        if (z) {
            this.progressBarBackground = view.requireViewById(R.id.bluetooth_tile_dialog_progress_background);
            this.titleTextView = (TextView) view.requireViewById(R.id.bluetooth_tile_dialog_title);
            this.subtitleTextView = (TextView) view.requireViewById(R.id.bluetooth_tile_dialog_subtitle);
            this.doneButton = (Button) view.requireViewById(R.id.done_button);
        } else {
            this.bluetoothToggleLayout = view.requireViewById(R.id.bluetooth_toggle_layout);
            this.autoOnToggleRow = view.requireViewById(R.id.bluetooth_auto_on_toggle_row);
            this.entryBackgroundActive = view.getContext().getDrawable(R.drawable.settingslib_entry_bg_on);
            this.entryBackgroundActiveStart = view.getContext().getDrawable(R.drawable.settingslib_entry_bg_on_start);
            this.entryBackgroundActiveEnd = view.getContext().getDrawable(R.drawable.settingslib_entry_bg_on_end);
            this.entryBackgroundActiveMiddle = view.getContext().getDrawable(R.drawable.settingslib_entry_bg_on_middle);
            this.entryBackgroundInactive = view.getContext().getDrawable(R.drawable.settingslib_entry_bg_off);
            this.entryBackgroundInactiveStart = view.getContext().getDrawable(R.drawable.settingslib_entry_bg_off_start);
            this.entryBackgroundInactiveEnd = view.getContext().getDrawable(R.drawable.settingslib_entry_bg_off_end);
            this.entryBackgroundInactiveMiddle = view.getContext().getDrawable(R.drawable.settingslib_entry_bg_off_middle);
        }
        CompoundButton compoundButton = this.bluetoothToggle;
        if (compoundButton == null) {
            compoundButton = null;
        }
        int i = 0;
        BluetoothDetailsContentManager$setupToggle$1 bluetoothDetailsContentManager$setupToggle$1 = new BluetoothDetailsContentManager$setupToggle$1(i);
        bluetoothDetailsContentManager$setupToggle$1.this$0 = this;
        VarHandle.storeStoreFence();
        compoundButton.setOnCheckedChangeListener(bluetoothDetailsContentManager$setupToggle$1);
        View view2 = this.bluetoothToggleLayout;
        if (view2 != null) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(4);
            anonymousClass1.this$0 = this;
            VarHandle.storeStoreFence();
            view2.setOnClickListener(anonymousClass1);
        }
        View view3 = this.autoOnToggleLayout;
        if (view3 == null) {
            view3 = null;
        }
        view3.setVisibility(this.initialUiProperties.getAutoOnToggleVisibility());
        CompoundButton compoundButton2 = this.autoOnToggle;
        if (compoundButton2 == null) {
            compoundButton2 = null;
        }
        int i2 = 1;
        BluetoothDetailsContentManager$setupToggle$1 bluetoothDetailsContentManager$setupToggle$12 = new BluetoothDetailsContentManager$setupToggle$1(i2);
        bluetoothDetailsContentManager$setupToggle$12.this$0 = this;
        VarHandle.storeStoreFence();
        compoundButton2.setOnCheckedChangeListener(bluetoothDetailsContentManager$setupToggle$12);
        View view4 = this.autoOnToggleRow;
        if (view4 != null) {
            AnonymousClass1 anonymousClass12 = new AnonymousClass1(5);
            anonymousClass12.this$0 = this;
            VarHandle.storeStoreFence();
            view4.setOnClickListener(anonymousClass12);
        }
        RecyclerView recyclerView = this.deviceListView;
        if (recyclerView == null) {
            recyclerView = null;
        }
        View view5 = this.contentView;
        if (view5 == null) {
            view5 = null;
        }
        recyclerView.setLayoutManager(new LinearLayoutManager(view5.getContext()));
        recyclerView.setAdapter(this.deviceItemAdapter);
        if (!z) {
            RecyclerView recyclerView2 = this.deviceListView;
            if (recyclerView2 == null) {
                recyclerView2 = null;
            }
            BluetoothDetailsContentManager$setupRecyclerView$2 bluetoothDetailsContentManager$setupRecyclerView$2 = new BluetoothDetailsContentManager$setupRecyclerView$2();
            bluetoothDetailsContentManager$setupRecyclerView$2.this$0 = this;
            VarHandle.storeStoreFence();
            recyclerView2.addItemDecoration(bluetoothDetailsContentManager$setupRecyclerView$2);
        }
        Button button = this.doneButton;
        if (button != null) {
            AnonymousClass1 anonymousClass13 = new AnonymousClass1(i);
            anonymousClass13.this$0 = this;
            VarHandle.storeStoreFence();
            button.setOnClickListener(anonymousClass13);
        }
        TextView textView = this.subtitleTextView;
        if (textView != null) {
            textView.setText(view.getContext().getString(this.initialUiProperties.getSubTitleResId()));
        }
        View view6 = this.seeAllButton;
        if (view6 == null) {
            view6 = null;
        }
        AnonymousClass1 anonymousClass14 = new AnonymousClass1(i2);
        anonymousClass14.this$0 = this;
        VarHandle.storeStoreFence();
        view6.setOnClickListener(anonymousClass14);
        View view7 = this.pairNewDeviceButton;
        if (view7 == null) {
            view7 = null;
        }
        AnonymousClass1 anonymousClass15 = new AnonymousClass1(2);
        anonymousClass15.this$0 = this;
        VarHandle.storeStoreFence();
        view7.setOnClickListener(anonymousClass15);
        Button button2 = this.audioSharingButton;
        if (button2 == null) {
            button2 = null;
        }
        AnonymousClass1 anonymousClass16 = new AnonymousClass1(3);
        anonymousClass16.this$0 = this;
        VarHandle.storeStoreFence();
        button2.setOnClickListener(anonymousClass16);
        button2.setAccessibilityDelegate(new BluetoothDetailsContentManager$bind$4$2(view, 0));
        if (z) {
            View view8 = this.scrollViewContent;
            if (view8 == null) {
                view8 = null;
            }
            view8.setMinimumHeight(view8.getResources().getDimensionPixelSize(this.initialUiProperties.getScrollViewMinHeightResId()));
            view8.getLayoutParams().height = Math.max(this.cachedContentHeight, view8.getMinimumHeight());
        }
        CoroutineScope coroutineScope2 = this.coroutineScope;
        if (coroutineScope2 == null) {
            coroutineScope2 = null;
        }
        BuildersKt.launch$default(coroutineScope2, null, null, new BluetoothDetailsContentManager$updateDetailsUI$1(detailsUIState, this, systemUIDialog, null), 3);
    }

    public final StateFlow getBluetoothAutoOnToggle() {
        return FlowKt.asStateFlow(this.mutableBluetoothAutoOnToggle);
    }

    public final StateFlow getBluetoothStateToggle() {
        return FlowKt.asStateFlow(this.mutableBluetoothStateToggle);
    }

    public final StateFlow getContentHeight() {
        return FlowKt.asStateFlow(this.mutableContentHeight);
    }

    public final StateFlow getDeviceItemClick() {
        return FlowKt.asStateFlow(this.mutableDeviceItemClick);
    }

    @Override // com.android.systemui.bluetooth.qsdialog.BluetoothTileDialogCallback
    public void onAudioSharingButtonClicked(View view) {
        this.uiEventLogger.log(BluetoothTileDialogUiEvent.BLUETOOTH_AUDIO_SHARING_BUTTON_CLICKED);
        Intent intent = new Intent(ACTION_AUDIO_SHARING);
        Bundle bundle = new Bundle();
        bundle.putBoolean("START_LE_AUDIO_SHARING", true);
        intent.putExtra(":settings:show_fragment_args", bundle);
        startSettingsActivity(intent, view);
    }

    public final void onAudioSharingButtonUpdated(int i, String str, boolean z) {
        Button button = this.audioSharingButton;
        if (button == null) {
            button = null;
        }
        button.setVisibility(i);
        if (str != null) {
            button.setText(str);
        }
        button.setActivated(z);
    }

    public final void onBluetoothStateUpdated(boolean z, BluetoothDetailsContentViewModel.UiProperties uiProperties) {
        CompoundButton compoundButton = this.bluetoothToggle;
        if (compoundButton == null) {
            compoundButton = null;
        }
        compoundButton.setChecked(z);
        compoundButton.setEnabled(true);
        View view = this.bluetoothToggleLayout;
        if (view != null) {
            view.setEnabled(true);
        }
        TextView textView = this.subtitleTextView;
        if (textView != null) {
            View view2 = this.contentView;
            if (view2 == null) {
                view2 = null;
            }
            textView.setText(view2.getContext().getString(uiProperties.getSubTitleResId()));
        }
        View view3 = this.autoOnToggleLayout;
        (view3 != null ? view3 : null).setVisibility(uiProperties.getAutoOnToggleVisibility());
    }

    public final Object onDeviceItemUpdated(List<DeviceItem> list, boolean z, boolean z2, Continuation continuation) {
        this.showSeeAll = z;
        Object objWithContext = BuildersKt.withContext(this.mainDispatcher, new C12402(list, z, z2, null), continuation);
        return objWithContext == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithContext : Unit.INSTANCE;
    }

    @Override // com.android.systemui.bluetooth.qsdialog.BluetoothTileDialogCallback
    public void onPairNewDeviceClicked(View view) {
        this.uiEventLogger.log(BluetoothTileDialogUiEvent.PAIR_NEW_DEVICE_CLICKED);
        startSettingsActivity(new Intent(ACTION_PAIR_NEW_DEVICE), view);
    }

    @Override // com.android.systemui.bluetooth.qsdialog.BluetoothTileDialogCallback
    public void onSeeAllClicked(View view) {
        this.uiEventLogger.log(BluetoothTileDialogUiEvent.SEE_ALL_CLICKED);
        startSettingsActivity(new Intent(ACTION_PREVIOUSLY_CONNECTED_DEVICE), view);
    }

    public final void releaseView() {
        Iterator<E> it = this.listeners.iterator();
        while (true) {
            if (!it.hasNext()) {
                MutableStateFlow mutableStateFlow = this.mutableContentHeight;
                View view = this.scrollViewContent;
                mutableStateFlow.setValue(Integer.valueOf((view != null ? view : null).getMeasuredHeight()));
                return;
            } else {
                if (it.next() != null) {
                    Status$$ExternalSyntheticBUOutline0.m();
                    return;
                }
                this.listeners.remove(null);
            }
        }
    }

    public final void removeListener(Listener listener) {
        this.listeners.remove(listener);
    }

    public final void start() {
        ((SystemClockImpl) this.systemClock).getClass();
        this.lastUiUpdateMs = android.os.SystemClock.elapsedRealtime();
    }

    public final void startSettingsActivity(Intent intent, View view) {
        CoroutineScope coroutineScope = this.coroutineScope;
        if (coroutineScope == null) {
            coroutineScope = null;
        }
        if (CoroutineScopeKt.isActive(coroutineScope)) {
            intent.setFlags(335544320);
            DialogTransitionAnimator dialogTransitionAnimator = this.dialogTransitionAnimator;
            DialogTransitionAnimator.Companion companion = DialogTransitionAnimator.Companion;
            ActivityTransitionAnimator.Controller controllerCreateActivityTransitionController = dialogTransitionAnimator.createActivityTransitionController(view, (Integer) null);
            if (controllerCreateActivityTransitionController == null) {
                CoroutineScope coroutineScope2 = this.coroutineScope;
                if (coroutineScope2 == null) {
                    coroutineScope2 = null;
                }
                CoroutineScopeKt.cancel(coroutineScope2, null);
            }
            this.activityStarter.postStartActivityDismissingKeyguard(intent, 0, controllerCreateActivityTransitionController);
        }
    }
}
