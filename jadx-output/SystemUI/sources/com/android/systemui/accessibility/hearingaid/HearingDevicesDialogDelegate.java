package com.android.systemui.accessibility.hearingaid;

import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.media.AudioManager;
import android.os.Bundle;
import android.util.ArrayMap;
import android.util.ArraySet;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.Space;
import android.widget.Spinner;
import android.widget.SpinnerAdapter;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.android.settingslib.bluetooth.BluetoothCallback;
import com.android.settingslib.bluetooth.CachedBluetoothDevice;
import com.android.settingslib.bluetooth.LocalBluetoothManager;
import com.android.settingslib.bluetooth.LocalBluetoothProfileManager;
import com.android.settingslib.bluetooth.VolumeControlProfile;
import com.android.settingslib.bluetooth.hearingdevices.AmbientVolumeController;
import com.android.settingslib.bluetooth.hearingdevices.metrics.HearingDeviceLocalDataManager;
import com.android.settingslib.bluetooth.hearingdevices.ui.AmbientVolumeUiController;
import com.android.settingslib.bluetooth.hearingdevices.ui.HearingDevicesSpinnerAdapter;
import com.android.settingslib.bluetooth.hearingdevices.ui.PresetUiController;
import com.android.settingslib.utils.ThreadUtils;
import com.android.systemui.R;
import com.android.systemui.accessibility.hearingaid.HearingDevicesInputRoutingController;
import com.android.systemui.animation.DialogTransitionAnimator;
import com.android.systemui.animation.back.BackAnimationSpec;
import com.android.systemui.bluetooth.qsdialog.ActiveHearingDeviceItemFactory;
import com.android.systemui.bluetooth.qsdialog.AvailableHearingDeviceItemFactory;
import com.android.systemui.bluetooth.qsdialog.ConnectedHearingDeviceItemFactory;
import com.android.systemui.bluetooth.qsdialog.DeviceItem;
import com.android.systemui.bluetooth.qsdialog.SavedHearingDeviceItemFactory;
import com.android.systemui.plugins.ActivityStarter;
import com.android.systemui.qs.shared.QSSettingsPackageRepository;
import com.android.systemui.shade.domain.interactor.ShadeDialogContextInteractor;
import com.android.systemui.statusbar.phone.SystemUIDialog;
import com.google.common.collect.HashBiMap;
import com.google.common.util.concurrent.ListeningExecutorService;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class HearingDevicesDialogDelegate implements SystemUIDialog.Delegate, BluetoothCallback {
    static final String ACTION_BLUETOOTH_DEVICE_DETAILS = "com.android.settings.BLUETOOTH_DEVICE_DETAIL_SETTINGS";
    static final Intent LIVE_CAPTION_INTENT = new Intent("com.android.settings.action.live_caption");
    public final ActivityStarter mActivityStarter;
    public AmbientVolumeUiController mAmbientUiController;
    public final AudioManager mAudioManager;
    public final Executor mBgExecutor;
    public HearingDevicesListAdapter mDeviceListAdapter;
    public SystemUIDialog mDialog;
    public final DialogTransitionAnimator mDialogTransitionAnimator;
    public final List mHearingDeviceItemFactoryList = List.of(new ActiveHearingDeviceItemFactory(), new AvailableHearingDeviceItemFactory(), new ConnectedHearingDeviceItemFactory(), new SavedHearingDeviceItemFactory());
    public HearingDevicesSpinnerAdapter mInputRoutingAdapter;
    public HearingDevicesInputRoutingController mInputRoutingController;
    public final HearingDevicesInputRoutingController.Factory mInputRoutingControllerFactory;
    public View mInputRoutingLayout;
    public final int mLaunchSourceId;
    public final LocalBluetoothManager mLocalBluetoothManager;
    public final Executor mMainExecutor;
    public PresetUiController mPresetUiController;
    public final QSSettingsPackageRepository mQSSettingsPackageRepository;
    public final ShadeDialogContextInteractor mShadeDialogContextInteractor;
    public final boolean mShowPairNewDevice;
    public final SystemUIDialog.Factory mSystemUIDialogFactory;
    public final HearingDevicesUiEventLogger mUiEventLogger;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.accessibility.hearingaid.HearingDevicesDialogDelegate$4, reason: invalid class name */
    public final class AnonymousClass4 extends View.AccessibilityDelegate {
        @Override // android.view.View.AccessibilityDelegate
        public final void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfo accessibilityNodeInfo) {
            accessibilityNodeInfo.removeAction(AccessibilityNodeInfo.AccessibilityAction.ACTION_LONG_CLICK);
            super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.accessibility.hearingaid.HearingDevicesDialogDelegate$5, reason: invalid class name */
    public final class AnonymousClass5 implements AdapterView.OnItemSelectedListener {
        public /* synthetic */ HearingDevicesDialogDelegate this$0;

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public final void onItemSelected(AdapterView adapterView, View view, int i, long j) {
            this.this$0.mInputRoutingAdapter.setSelected(i);
            HearingDevicesDialogDelegate hearingDevicesDialogDelegate = this.this$0;
            hearingDevicesDialogDelegate.mUiEventLogger.log(HearingDevicesUiEvent.HEARING_DEVICES_INPUT_ROUTING_SELECT, hearingDevicesDialogDelegate.mLaunchSourceId);
            this.this$0.mInputRoutingController.selectInputRouting(i);
        }

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public final void onNothingSelected(AdapterView adapterView) {
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public interface Factory {
        HearingDevicesDialogDelegate create(boolean z, int i);
    }

    /* renamed from: $r8$lambda$-ESeXBO2Lv2399_HTX4CodKtqIk, reason: not valid java name */
    public static /* synthetic */ void m5443$r8$lambda$ESeXBO2Lv2399_HTX4CodKtqIk(HearingDevicesDialogDelegate hearingDevicesDialogDelegate, SystemUIDialog systemUIDialog) {
        List<DeviceItem> hearingDeviceItemList = hearingDevicesDialogDelegate.getHearingDeviceItemList();
        CachedBluetoothDevice activeHearingDevice = getActiveHearingDevice(hearingDeviceItemList);
        hearingDevicesDialogDelegate.mLocalBluetoothManager.getEventManager().registerCallback(hearingDevicesDialogDelegate);
        Executor executor = hearingDevicesDialogDelegate.mMainExecutor;
        HearingDevicesDialogDelegate$$ExternalSyntheticLambda10 hearingDevicesDialogDelegate$$ExternalSyntheticLambda10 = new HearingDevicesDialogDelegate$$ExternalSyntheticLambda10();
        hearingDevicesDialogDelegate$$ExternalSyntheticLambda10.f$0 = hearingDevicesDialogDelegate;
        hearingDevicesDialogDelegate$$ExternalSyntheticLambda10.f$1 = systemUIDialog;
        hearingDevicesDialogDelegate$$ExternalSyntheticLambda10.f$2 = hearingDeviceItemList;
        hearingDevicesDialogDelegate$$ExternalSyntheticLambda10.f$3 = activeHearingDevice;
        VarHandle.storeStoreFence();
        executor.execute(hearingDevicesDialogDelegate$$ExternalSyntheticLambda10);
    }

    /* renamed from: $r8$lambda$uzL8ppYFBB4unrVvICH-DXZheBg, reason: not valid java name */
    public static void m5444$r8$lambda$uzL8ppYFBB4unrVvICHDXZheBg(HearingDevicesDialogDelegate hearingDevicesDialogDelegate, SystemUIDialog systemUIDialog, List list, CachedBluetoothDevice cachedBluetoothDevice) throws Resources.NotFoundException {
        RecyclerView recyclerView = (RecyclerView) systemUIDialog.requireViewById(R.id.device_list);
        recyclerView.setLayoutManager(new LinearLayoutManager(systemUIDialog.getContext()));
        HearingDevicesListAdapter hearingDevicesListAdapter = new HearingDevicesListAdapter();
        hearingDevicesListAdapter.mItemList = list;
        hearingDevicesListAdapter.mCallback = hearingDevicesDialogDelegate;
        VarHandle.storeStoreFence();
        hearingDevicesDialogDelegate.mDeviceListAdapter = hearingDevicesListAdapter;
        recyclerView.setAdapter(hearingDevicesListAdapter);
        hearingDevicesDialogDelegate.setupPairNewDeviceButton(systemUIDialog);
        hearingDevicesDialogDelegate.setupPresetControls(cachedBluetoothDevice);
        HearingDevicesInputRoutingController hearingDevicesInputRoutingControllerCreate = hearingDevicesDialogDelegate.mInputRoutingControllerFactory.create(systemUIDialog.getContext());
        hearingDevicesDialogDelegate.mInputRoutingController = hearingDevicesInputRoutingControllerCreate;
        hearingDevicesInputRoutingControllerCreate.setDevice(cachedBluetoothDevice);
        Spinner spinner = (Spinner) systemUIDialog.requireViewById(R.id.input_routing_spinner);
        HearingDevicesSpinnerAdapter hearingDevicesSpinnerAdapter = new HearingDevicesSpinnerAdapter(systemUIDialog.getContext());
        hearingDevicesDialogDelegate.mInputRoutingAdapter = hearingDevicesSpinnerAdapter;
        hearingDevicesSpinnerAdapter.addAll(HearingDevicesInputRoutingController.getInputRoutingOptions(systemUIDialog.getContext()));
        spinner.setAdapter((SpinnerAdapter) hearingDevicesDialogDelegate.mInputRoutingAdapter);
        spinner.setAccessibilityDelegate(new AnonymousClass4());
        int userPreferredInputRoutingValue = hearingDevicesDialogDelegate.mInputRoutingController.getUserPreferredInputRoutingValue();
        spinner.setSelection(userPreferredInputRoutingValue, false);
        hearingDevicesDialogDelegate.mInputRoutingAdapter.setSelected(userPreferredInputRoutingValue);
        AnonymousClass5 anonymousClass5 = new AnonymousClass5();
        anonymousClass5.this$0 = hearingDevicesDialogDelegate;
        VarHandle.storeStoreFence();
        spinner.setOnItemSelectedListener(anonymousClass5);
        hearingDevicesDialogDelegate.mInputRoutingLayout = systemUIDialog.requireViewById(R.id.input_routing_layout);
        HearingDevicesInputRoutingController hearingDevicesInputRoutingController = hearingDevicesDialogDelegate.mInputRoutingController;
        HearingDevicesDialogDelegate$$ExternalSyntheticLambda11 hearingDevicesDialogDelegate$$ExternalSyntheticLambda11 = new HearingDevicesDialogDelegate$$ExternalSyntheticLambda11(1);
        hearingDevicesDialogDelegate$$ExternalSyntheticLambda11.f$0 = hearingDevicesDialogDelegate;
        VarHandle.storeStoreFence();
        hearingDevicesInputRoutingController.isInputRoutingControlAvailable(hearingDevicesDialogDelegate$$ExternalSyntheticLambda11);
        hearingDevicesDialogDelegate.setupAmbientControls(cachedBluetoothDevice);
        hearingDevicesDialogDelegate.setupRelatedToolsView(systemUIDialog);
    }

    public HearingDevicesDialogDelegate(boolean z, int i, SystemUIDialog.Factory factory, ActivityStarter activityStarter, DialogTransitionAnimator dialogTransitionAnimator, LocalBluetoothManager localBluetoothManager, Executor executor, Executor executor2, AudioManager audioManager, HearingDevicesUiEventLogger hearingDevicesUiEventLogger, QSSettingsPackageRepository qSSettingsPackageRepository, HearingDevicesInputRoutingController.Factory factory2, ShadeDialogContextInteractor shadeDialogContextInteractor) {
        this.mShowPairNewDevice = z;
        this.mSystemUIDialogFactory = factory;
        this.mActivityStarter = activityStarter;
        this.mDialogTransitionAnimator = dialogTransitionAnimator;
        this.mLocalBluetoothManager = localBluetoothManager;
        this.mMainExecutor = executor;
        this.mBgExecutor = executor2;
        this.mAudioManager = audioManager;
        localBluetoothManager.getProfileManager();
        this.mUiEventLogger = hearingDevicesUiEventLogger;
        this.mLaunchSourceId = i;
        this.mQSSettingsPackageRepository = qSSettingsPackageRepository;
        this.mInputRoutingControllerFactory = factory2;
        this.mShadeDialogContextInteractor = shadeDialogContextInteractor;
    }

    public static CachedBluetoothDevice getActiveHearingDevice(List list) {
        return (CachedBluetoothDevice) list.stream().filter(new HearingDevicesDialogDelegate$$ExternalSyntheticLambda7(1)).map(new HearingDevicesDialogDelegate$$ExternalSyntheticLambda15()).findFirst().orElse(null);
    }

    private List<DeviceItem> getHearingDeviceItemList() {
        LocalBluetoothManager localBluetoothManager = this.mLocalBluetoothManager;
        if (localBluetoothManager == null || !localBluetoothManager.getBluetoothAdapter().mAdapter.isEnabled()) {
            return Collections.EMPTY_LIST;
        }
        Stream<CachedBluetoothDevice> stream = localBluetoothManager.getCachedDeviceManager().getCachedDevicesCopy().stream();
        HearingDevicesDialogDelegate$$ExternalSyntheticLambda6 hearingDevicesDialogDelegate$$ExternalSyntheticLambda6 = new HearingDevicesDialogDelegate$$ExternalSyntheticLambda6();
        hearingDevicesDialogDelegate$$ExternalSyntheticLambda6.f$0 = this;
        VarHandle.storeStoreFence();
        return (List) stream.map(hearingDevicesDialogDelegate$$ExternalSyntheticLambda6).filter(new HearingDevicesDialogDelegate$$ExternalSyntheticLambda7(0)).collect(Collectors.toList());
    }

    private void setupAmbientControls(CachedBluetoothDevice cachedBluetoothDevice) {
        AmbientVolumeLayout ambientVolumeLayout = (AmbientVolumeLayout) this.mDialog.requireViewById(R.id.ambient_layout);
        ambientVolumeLayout.mUiEventLogger = this.mUiEventLogger;
        ambientVolumeLayout.mLaunchSourceId = this.mLaunchSourceId;
        Context context = this.mDialog.getContext();
        AmbientVolumeUiController ambientVolumeUiController = new AmbientVolumeUiController();
        ambientVolumeUiController.mCachedDevices = new ArraySet();
        ambientVolumeUiController.mSideToDeviceMap = HashBiMap.create();
        ambientVolumeUiController.mRangeInitializedSliderSides = new ArraySet();
        int i = 1;
        ambientVolumeUiController.mShowUiWhenLocalDataExist = true;
        ambientVolumeUiController.mStarted = false;
        ambientVolumeUiController.mContext = context;
        LocalBluetoothManager localBluetoothManager = this.mLocalBluetoothManager;
        ambientVolumeUiController.mEventManager = localBluetoothManager.getEventManager();
        ambientVolumeUiController.mAmbientLayout = ambientVolumeLayout;
        ambientVolumeLayout.setListener(ambientVolumeUiController);
        LocalBluetoothProfileManager profileManager = localBluetoothManager.getProfileManager();
        AmbientVolumeController ambientVolumeController = new AmbientVolumeController();
        ambientVolumeController.mDeviceAmbientControlsMap = new ArrayMap();
        ambientVolumeController.mDeviceCallbackMap = new ArrayMap();
        ambientVolumeController.mDeviceAmbientStateMap = new ArrayMap();
        ambientVolumeController.mProfileManager = profileManager;
        VolumeControlProfile volumeControlProfile = profileManager.getVolumeControlProfile();
        ambientVolumeController.mVolumeControlProfile = volumeControlProfile;
        if (volumeControlProfile != null && !volumeControlProfile.mIsProfileReady) {
            ((CopyOnWriteArrayList) profileManager.mServiceListeners).add(ambientVolumeController);
        }
        ambientVolumeController.mCallback = ambientVolumeUiController;
        VarHandle.storeStoreFence();
        ambientVolumeUiController.mVolumeController = ambientVolumeController;
        HearingDeviceLocalDataManager hearingDeviceLocalDataManager = new HearingDeviceLocalDataManager(context);
        ambientVolumeUiController.mLocalDataManager = hearingDeviceLocalDataManager;
        ListeningExecutorService backgroundExecutor = ThreadUtils.getBackgroundExecutor();
        hearingDeviceLocalDataManager.mListener = ambientVolumeUiController;
        hearingDeviceLocalDataManager.mListenerExecutor = backgroundExecutor;
        VarHandle.storeStoreFence();
        this.mAmbientUiController = ambientVolumeUiController;
        ambientVolumeUiController.setShowUiWhenLocalDataExist(false);
        this.mAmbientUiController.loadDevice(cachedBluetoothDevice);
        Executor executor = this.mBgExecutor;
        HearingDevicesDialogDelegate$$ExternalSyntheticLambda5 hearingDevicesDialogDelegate$$ExternalSyntheticLambda5 = new HearingDevicesDialogDelegate$$ExternalSyntheticLambda5(i);
        hearingDevicesDialogDelegate$$ExternalSyntheticLambda5.f$0 = this;
        VarHandle.storeStoreFence();
        executor.execute(hearingDevicesDialogDelegate$$ExternalSyntheticLambda5);
    }

    private void setupPairNewDeviceButton(SystemUIDialog systemUIDialog) {
        Button button = (Button) systemUIDialog.requireViewById(R.id.pair_new_device_button);
        boolean z = this.mShowPairNewDevice;
        button.setVisibility(z ? 0 : 8);
        if (z) {
            HearingDevicesDialogDelegate$$ExternalSyntheticLambda0 hearingDevicesDialogDelegate$$ExternalSyntheticLambda0 = new HearingDevicesDialogDelegate$$ExternalSyntheticLambda0();
            hearingDevicesDialogDelegate$$ExternalSyntheticLambda0.f$0 = this;
            hearingDevicesDialogDelegate$$ExternalSyntheticLambda0.f$1 = systemUIDialog;
            VarHandle.storeStoreFence();
            button.setOnClickListener(hearingDevicesDialogDelegate$$ExternalSyntheticLambda0);
        }
    }

    private void setupPresetControls(CachedBluetoothDevice cachedBluetoothDevice) {
        PresetLayout presetLayout = (PresetLayout) this.mDialog.requireViewById(R.id.preset_layout_new);
        presetLayout.setUiEventLogger(this.mUiEventLogger, this.mLaunchSourceId);
        PresetUiController presetUiController = new PresetUiController(this.mDialog.getContext(), this.mLocalBluetoothManager, presetLayout);
        this.mPresetUiController = presetUiController;
        presetUiController.setHideUiWhenHapDisconnected(true);
        this.mPresetUiController.loadDevice(cachedBluetoothDevice);
        Executor executor = this.mBgExecutor;
        HearingDevicesDialogDelegate$$ExternalSyntheticLambda5 hearingDevicesDialogDelegate$$ExternalSyntheticLambda5 = new HearingDevicesDialogDelegate$$ExternalSyntheticLambda5(2);
        hearingDevicesDialogDelegate$$ExternalSyntheticLambda5.f$0 = this;
        VarHandle.storeStoreFence();
        executor.execute(hearingDevicesDialogDelegate$$ExternalSyntheticLambda5);
    }

    private void setupRelatedToolsView(SystemUIDialog systemUIDialog) throws Resources.NotFoundException {
        Context context = systemUIDialog.getContext();
        ArrayList arrayList = new ArrayList();
        PackageManager packageManager = context.getPackageManager();
        Intent intent = LIVE_CAPTION_INTENT;
        intent.setPackage(packageManager.getSystemCaptionsServicePackageName());
        ToolItem toolItem = !packageManager.queryIntentActivities(intent, 0).isEmpty() ? new ToolItem(context.getString(R.string.quick_settings_hearing_devices_live_caption_title), context.getDrawable(R.drawable.ic_volume_odi_captions), intent, true) : null;
        if (toolItem != null) {
            arrayList.add(toolItem);
        }
        try {
            arrayList.addAll(HearingDevicesToolItemParser.parseStringArray(context, context.getResources().getStringArray(R.array.config_quickSettingsHearingDevicesRelatedToolName), context.getResources().getStringArray(R.array.config_quickSettingsHearingDevicesRelatedToolIcon)));
        } catch (Resources.NotFoundException unused) {
            Log.i("HearingDevicesDialogDelegate", "No hearing devices related tool config resource");
        }
        systemUIDialog.requireViewById(R.id.tools_layout).setVisibility(arrayList.isEmpty() ? 8 : 0);
        LinearLayout linearLayout = (LinearLayout) systemUIDialog.requireViewById(R.id.tools_container);
        for (int i = 0; i < arrayList.size(); i++) {
            ToolItem toolItem2 = (ToolItem) arrayList.get(i);
            View viewInflate = LayoutInflater.from(context).inflate(R.layout.hearing_tool_item, (ViewGroup) linearLayout, false);
            ImageView imageView = (ImageView) viewInflate.requireViewById(R.id.tool_icon);
            TextView textView = (TextView) viewInflate.requireViewById(R.id.tool_name);
            viewInflate.setContentDescription(toolItem2.getToolName());
            imageView.setImageDrawable(toolItem2.getToolIcon());
            if (toolItem2.isCustomIcon) {
                imageView.getDrawable().mutate().setTint(context.getColor(android.R.color.primary_text_default_material_light));
            }
            textView.setText(toolItem2.getToolName());
            Intent toolIntent = toolItem2.getToolIntent();
            HearingDevicesDialogDelegate$$ExternalSyntheticLambda1 hearingDevicesDialogDelegate$$ExternalSyntheticLambda1 = new HearingDevicesDialogDelegate$$ExternalSyntheticLambda1();
            hearingDevicesDialogDelegate$$ExternalSyntheticLambda1.f$0 = this;
            hearingDevicesDialogDelegate$$ExternalSyntheticLambda1.f$1 = toolIntent;
            hearingDevicesDialogDelegate$$ExternalSyntheticLambda1.f$2 = viewInflate;
            VarHandle.storeStoreFence();
            viewInflate.setOnClickListener(hearingDevicesDialogDelegate$$ExternalSyntheticLambda1);
            linearLayout.addView(viewInflate);
            if (i != arrayList.size() - 1) {
                int dimensionPixelSize = context.getResources().getDimensionPixelSize(R.dimen.hearing_devices_layout_margin);
                Space space = new Space(context);
                space.setLayoutParams(new LinearLayout.LayoutParams(dimensionPixelSize, 0));
                linearLayout.addView(space);
            }
        }
    }

    @Override // com.android.systemui.statusbar.phone.SystemUIDialog.Delegate, com.android.systemui.statusbar.phone.DialogDelegate
    public final void beforeCreate(Dialog dialog, Bundle bundle) {
        SystemUIDialog systemUIDialog = (SystemUIDialog) dialog;
        systemUIDialog.setTitle(R.string.quick_settings_hearing_devices_dialog_title);
        systemUIDialog.setView(LayoutInflater.from(systemUIDialog.getContext()).inflate(R.layout.hearing_devices_tile_dialog, (ViewGroup) null));
        HearingDevicesDialogDelegate$$ExternalSyntheticLambda2 hearingDevicesDialogDelegate$$ExternalSyntheticLambda2 = new HearingDevicesDialogDelegate$$ExternalSyntheticLambda2();
        hearingDevicesDialogDelegate$$ExternalSyntheticLambda2.f$0 = this;
        hearingDevicesDialogDelegate$$ExternalSyntheticLambda2.f$1 = systemUIDialog;
        VarHandle.storeStoreFence();
        systemUIDialog.setNegativeButton(R.string.hearing_devices_settings_button, hearingDevicesDialogDelegate$$ExternalSyntheticLambda2, false);
        systemUIDialog.setButton(-1, R.string.quick_settings_done, null, true);
    }

    @Override // com.android.systemui.statusbar.phone.SystemUIDialog.Delegate, com.android.systemui.statusbar.phone.DialogDelegate
    public /* bridge */ /* synthetic */ void beforeDismiss(Dialog dialog) {
        super.beforeDismiss(dialog);
    }

    @Override // com.android.systemui.statusbar.phone.SystemUIDialog.Delegate
    public final SystemUIDialog createDialog() {
        SystemUIDialog systemUIDialogCreate = this.mSystemUIDialogFactory.create(this.mShadeDialogContextInteractor.getContext(), this);
        SystemUIDialog systemUIDialog = this.mDialog;
        if (systemUIDialog != null) {
            systemUIDialog.dismiss();
        }
        this.mDialog = systemUIDialogCreate;
        return systemUIDialogCreate;
    }

    @Override // com.android.systemui.statusbar.phone.SystemUIDialog.Delegate, com.android.systemui.statusbar.phone.DialogDelegate
    public /* bridge */ /* synthetic */ boolean dispatchTouchEvent(Dialog dialog, MotionEvent motionEvent) {
        return super.dispatchTouchEvent(dialog, motionEvent);
    }

    @Override // com.android.systemui.statusbar.phone.SystemUIDialog.Delegate, com.android.systemui.statusbar.phone.DialogDelegate
    public /* bridge */ /* synthetic */ BackAnimationSpec getBackAnimationSpec(Function0 function0) {
        return super.getBackAnimationSpec(function0);
    }

    @Override // com.android.systemui.statusbar.phone.SystemUIDialog.Delegate, com.android.systemui.statusbar.phone.DialogDelegate
    public /* bridge */ /* synthetic */ int getHeight(Dialog dialog) {
        return super.getHeight(dialog);
    }

    @Override // com.android.systemui.statusbar.phone.SystemUIDialog.Delegate, com.android.systemui.statusbar.phone.DialogDelegate
    public /* bridge */ /* synthetic */ int getWidth(Dialog dialog) {
        return super.getWidth(dialog);
    }

    @Override // com.android.settingslib.bluetooth.BluetoothCallback
    public final void onAclConnectionStateChanged(CachedBluetoothDevice cachedBluetoothDevice, int i) {
        refreshDeviceUi(getHearingDeviceItemList());
    }

    @Override // com.android.settingslib.bluetooth.BluetoothCallback
    public final void onActiveDeviceChanged(CachedBluetoothDevice cachedBluetoothDevice, int i) {
        List<DeviceItem> hearingDeviceItemList = getHearingDeviceItemList();
        refreshDeviceUi(hearingDeviceItemList);
        Executor executor = this.mMainExecutor;
        HearingDevicesDialogDelegate$$ExternalSyntheticLambda4 hearingDevicesDialogDelegate$$ExternalSyntheticLambda4 = new HearingDevicesDialogDelegate$$ExternalSyntheticLambda4(0);
        hearingDevicesDialogDelegate$$ExternalSyntheticLambda4.f$0 = this;
        hearingDevicesDialogDelegate$$ExternalSyntheticLambda4.f$1 = hearingDeviceItemList;
        VarHandle.storeStoreFence();
        executor.execute(hearingDevicesDialogDelegate$$ExternalSyntheticLambda4);
    }

    @Override // com.android.systemui.statusbar.phone.SystemUIDialog.Delegate, com.android.systemui.statusbar.phone.DialogDelegate
    public /* bridge */ /* synthetic */ void onConfigurationChanged(Dialog dialog, Configuration configuration) {
        super.onConfigurationChanged(dialog, configuration);
    }

    @Override // com.android.systemui.statusbar.phone.SystemUIDialog.Delegate, com.android.systemui.statusbar.phone.DialogDelegate
    public final void onCreate(Dialog dialog, Bundle bundle) {
        SystemUIDialog systemUIDialog = (SystemUIDialog) dialog;
        if (this.mLocalBluetoothManager == null) {
            return;
        }
        View viewFindViewById = systemUIDialog.findViewById(android.R.id.custom);
        if (viewFindViewById != null && viewFindViewById.getParent() != null) {
            ((View) viewFindViewById.getParent()).setPadding(0, 0, 0, 0);
        }
        this.mUiEventLogger.log(HearingDevicesUiEvent.HEARING_DEVICES_DIALOG_SHOW, this.mLaunchSourceId);
        Executor executor = this.mBgExecutor;
        HearingDevicesDialogDelegate$$ExternalSyntheticLambda4 hearingDevicesDialogDelegate$$ExternalSyntheticLambda4 = new HearingDevicesDialogDelegate$$ExternalSyntheticLambda4(2);
        hearingDevicesDialogDelegate$$ExternalSyntheticLambda4.f$0 = this;
        hearingDevicesDialogDelegate$$ExternalSyntheticLambda4.f$1 = systemUIDialog;
        VarHandle.storeStoreFence();
        executor.execute(hearingDevicesDialogDelegate$$ExternalSyntheticLambda4);
    }

    @Override // com.android.settingslib.bluetooth.BluetoothCallback
    public final void onProfileConnectionStateChanged(CachedBluetoothDevice cachedBluetoothDevice, int i, int i2) {
        refreshDeviceUi(getHearingDeviceItemList());
    }

    @Override // com.android.systemui.statusbar.phone.SystemUIDialog.Delegate, com.android.systemui.statusbar.phone.DialogDelegate
    public /* bridge */ /* synthetic */ void onStart(Dialog dialog) {
        super.onStart(dialog);
    }

    @Override // com.android.systemui.statusbar.phone.SystemUIDialog.Delegate, com.android.systemui.statusbar.phone.DialogDelegate
    public final void onStop(Dialog dialog) {
        Executor executor = this.mBgExecutor;
        HearingDevicesDialogDelegate$$ExternalSyntheticLambda5 hearingDevicesDialogDelegate$$ExternalSyntheticLambda5 = new HearingDevicesDialogDelegate$$ExternalSyntheticLambda5(0);
        hearingDevicesDialogDelegate$$ExternalSyntheticLambda5.f$0 = this;
        VarHandle.storeStoreFence();
        executor.execute(hearingDevicesDialogDelegate$$ExternalSyntheticLambda5);
    }

    @Override // com.android.systemui.statusbar.phone.SystemUIDialog.Delegate, com.android.systemui.statusbar.phone.DialogDelegate
    public /* bridge */ /* synthetic */ boolean onTouchEvent(Dialog dialog, MotionEvent motionEvent) {
        return super.onTouchEvent(dialog, motionEvent);
    }

    @Override // com.android.systemui.statusbar.phone.SystemUIDialog.Delegate, com.android.systemui.statusbar.phone.DialogDelegate
    public /* bridge */ /* synthetic */ void onWindowFocusChanged(Dialog dialog, boolean z) {
        super.onWindowFocusChanged(dialog, z);
    }

    public final void refreshDeviceUi(List list) {
        Executor executor = this.mMainExecutor;
        HearingDevicesDialogDelegate$$ExternalSyntheticLambda4 hearingDevicesDialogDelegate$$ExternalSyntheticLambda4 = new HearingDevicesDialogDelegate$$ExternalSyntheticLambda4(1);
        hearingDevicesDialogDelegate$$ExternalSyntheticLambda4.f$0 = this;
        hearingDevicesDialogDelegate$$ExternalSyntheticLambda4.f$1 = list;
        VarHandle.storeStoreFence();
        executor.execute(hearingDevicesDialogDelegate$$ExternalSyntheticLambda4);
    }
}
