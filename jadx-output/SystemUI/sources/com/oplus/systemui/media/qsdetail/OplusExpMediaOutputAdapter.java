package com.oplus.systemui.media.qsdetail;

import android.app.WallpaperColors;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.Icon;
import android.media.AudioManager;
import android.os.Handler;
import android.text.TextUtils;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.graphics.drawable.IconCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.android.settingslib.media.MediaDevice;
import com.android.systemui.Dependency;
import com.android.systemui.R;
import com.android.systemui.media.dialog.MediaSwitchingController;
import com.android.systemui.monet.ColorScheme;
import com.android.systemui.plugins.VolumeDialogController;
import com.android.systemui.plugins.qs.DetailAdapter;
import com.android.systemui.plugins.qs.OplusQsDialogSupply;
import com.oplus.systemui.common.dialog.OplusQsDialogSupplyExportApi;
import com.oplus.systemui.common.dialog.OplusThemeSystemUiDialog;
import com.oplus.systemui.qs.base.util.QsColorUtil;
import com.oplus.systemui.qs.detail.OplusQSDetail;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;
import java.util.concurrent.Executor;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public class OplusExpMediaOutputAdapter implements DetailAdapter, OplusThemeSystemUiDialog.ILifeCycleCallback {
    public static final Companion Companion = new Companion();
    private static final String TAG = "OplusExpMediaOutputAdapter";
    private final Executor backgroundExecutor;
    private OplusExpMediaOutputAdapterLegacy mAdapter;
    private Button mAppButton;
    private ImageView mAppResourceIcon;
    private LinearLayout mCastAppLayout;
    private final Context mContext;
    private MediaSwitchingController.Callback mDeviceCallback;
    private LinearLayout mDeviceListLayout;
    private final ViewTreeObserver.OnGlobalLayoutListener mDeviceListLayoutListener;
    private RecyclerView mDevicesRecyclerView;
    private ImageView mHeaderIcon;
    private LinearLayout mHeaderInfo;
    private TextView mHeaderSubtitle;
    private TextView mHeaderTitle;
    public final boolean mIncludePlaybackAndAppMetadata;
    public final int mItemHeight;
    public final int mListMaxHeight;
    public final int mListPaddingTop;
    private LinearLayout mMediaMetadataSectionLayout;
    private final MediaSwitchingController mMediaOutputController;
    private TextView mStopButton;
    private final VolumeDialogController.Callbacks mVolumeCallback;
    private final VolumeDialogController mVolumeController;
    private WallpaperColors mWallpaperColors;
    private final Executor mainExecutor;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class LayoutManagerWrapper extends LinearLayoutManager {
        private final MediaSwitchingController controller;

        public LayoutManagerWrapper(Context context, MediaSwitchingController mediaSwitchingController) {
            super(context);
            this.controller = mediaSwitchingController;
        }

        @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
        public void onLayoutCompleted(RecyclerView.State state) {
            super.onLayoutCompleted(state);
            this.controller.setRefreshing(false);
            this.controller.refreshDataSetIfNeeded();
        }
    }

    public OplusExpMediaOutputAdapter(MediaSwitchingController mediaSwitchingController, Context context, Executor executor, Executor executor2) {
        this.mMediaOutputController = mediaSwitchingController;
        this.mContext = context;
        this.mainExecutor = executor;
        this.backgroundExecutor = executor2;
        OplusExpMediaOutputAdapterLegacy oplusExpMediaOutputAdapterLegacy = new OplusExpMediaOutputAdapterLegacy(mediaSwitchingController);
        AudioManager audioManager = (AudioManager) context.getSystemService("audio");
        oplusExpMediaOutputAdapterLegacy.mAudioManager = audioManager;
        if (audioManager != null) {
            oplusExpMediaOutputAdapterLegacy.mCurrentVolumeLevel = audioManager.getStreamVolume(3);
        }
        oplusExpMediaOutputAdapterLegacy.mMainExecutor = executor;
        oplusExpMediaOutputAdapterLegacy.mBackgroundExecutor = executor2;
        oplusExpMediaOutputAdapterLegacy.mOplusExpMediaVolumeController = new OplusExpMediaVolumeController();
        oplusExpMediaOutputAdapterLegacy.mMediaOutputColorSchemeLegacy = OplusExpMediaOutputColorSchemeLegacy.fromSystemColors(context);
        VarHandle.storeStoreFence();
        this.mAdapter = oplusExpMediaOutputAdapterLegacy;
        this.mListMaxHeight = context.getResources().getDimensionPixelSize(R.dimen.media_output_dialog_list_max_height);
        this.mItemHeight = context.getResources().getDimensionPixelSize(R.dimen.media_output_dialog_list_item_height);
        this.mListPaddingTop = context.getResources().getDimensionPixelSize(R.dimen.media_output_dialog_list_padding_top);
        this.mIncludePlaybackAndAppMetadata = true;
        OplusExpMediaOutputAdapter$mDeviceListLayoutListener$1 oplusExpMediaOutputAdapter$mDeviceListLayoutListener$1 = new OplusExpMediaOutputAdapter$mDeviceListLayoutListener$1();
        oplusExpMediaOutputAdapter$mDeviceListLayoutListener$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mDeviceListLayoutListener = oplusExpMediaOutputAdapter$mDeviceListLayoutListener$1;
        this.mVolumeController = (VolumeDialogController) Dependency.sDependency.getDependencyInner(VolumeDialogController.class);
        OplusExpMediaOutputAdapter$mVolumeCallback$1 oplusExpMediaOutputAdapter$mVolumeCallback$1 = new OplusExpMediaOutputAdapter$mVolumeCallback$1();
        oplusExpMediaOutputAdapter$mVolumeCallback$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mVolumeCallback = oplusExpMediaOutputAdapter$mVolumeCallback$1;
    }

    public static final void access$onStopButtonClick(OplusExpMediaOutputAdapter oplusExpMediaOutputAdapter) {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
            Log.d("SystemUi--QuickSettings", "OplusExpMediaOutputAdapter-->onStopButtonClick: release session");
        }
        oplusExpMediaOutputAdapter.mMediaOutputController.releaseSession();
        MediaSwitchingController.Callback callback = oplusExpMediaOutputAdapter.mDeviceCallback;
        if (callback != null) {
            callback.dismissDialog();
        }
    }

    public static final void access$refreshColorScheme(OplusExpMediaOutputAdapter oplusExpMediaOutputAdapter, Icon icon) {
        boolean z = QsColorUtil.isNeedDarkThemeColor(oplusExpMediaOutputAdapter.mContext, false) || (oplusExpMediaOutputAdapter.mContext.getResources().getConfiguration().uiMode & 48) == 32;
        WallpaperColors wallpaperColorsFromBitmap = WallpaperColors.fromBitmap(icon.getBitmap());
        if (Intrinsics.areEqual(wallpaperColorsFromBitmap, oplusExpMediaOutputAdapter.mWallpaperColors)) {
            return;
        }
        oplusExpMediaOutputAdapter.mWallpaperColors = wallpaperColorsFromBitmap;
        OplusExpMediaOutputColorSchemeLegacy oplusExpMediaOutputColorSchemeLegacyFromDynamicColors = OplusExpMediaOutputColorSchemeLegacy.Factory.fromDynamicColors(new ColorScheme(wallpaperColorsFromBitmap, z, 1), z, true);
        OplusExpMediaOutputAdapterLegacy oplusExpMediaOutputAdapterLegacy = oplusExpMediaOutputAdapter.mAdapter;
        if (oplusExpMediaOutputAdapterLegacy != null) {
            oplusExpMediaOutputAdapterLegacy.setMediaOutputColorSchemeLegacy(oplusExpMediaOutputColorSchemeLegacyFromDynamicColors);
        }
        Executor executor = (Executor) Dependency.sDependency.getDependencyInner(Dependency.MAIN_EXECUTOR);
        OplusExpMediaOutputAdapter$refreshColorScheme$1 oplusExpMediaOutputAdapter$refreshColorScheme$1 = new OplusExpMediaOutputAdapter$refreshColorScheme$1();
        oplusExpMediaOutputAdapter$refreshColorScheme$1.this$0 = oplusExpMediaOutputAdapter;
        VarHandle.storeStoreFence();
        executor.execute(oplusExpMediaOutputAdapter$refreshColorScheme$1);
    }

    private final CharSequence getStopButtonText() {
        return this.mContext.getText(R.string.media_output_dialog_button_stop_casting);
    }

    private final int getStopButtonVisibility() {
        MediaDevice currentConnectedMediaDevice = this.mMediaOutputController.getCurrentConnectedMediaDevice();
        boolean zIsActiveRemoteDevice = currentConnectedMediaDevice != null ? this.mMediaOutputController.isActiveRemoteDevice(currentConnectedMediaDevice) : false;
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
            OplusLockIconView$$ExternalSyntheticOutline0.m("getStopButtonVisibility isActiveRemoteDevice: ", "OplusExpMediaOutputAdapter-->", "SystemUi--QuickSettings", zIsActiveRemoteDevice);
        }
        return zIsActiveRemoteDevice ? 0 : 8;
    }

    @Override // com.android.systemui.plugins.qs.DetailAdapter
    public View createDetailView(Context context, ViewGroup viewGroup, boolean z) throws Resources.NotFoundException {
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.qs_exp_media_output_item, viewGroup, z);
        if (viewInflate == null) {
            return null;
        }
        this.mHeaderTitle = (TextView) viewInflate.findViewById(R.id.header_title);
        this.mHeaderSubtitle = (TextView) viewInflate.findViewById(R.id.header_subtitle);
        this.mHeaderIcon = (ImageView) viewInflate.findViewById(R.id.header_icon);
        this.mDevicesRecyclerView = (RecyclerView) viewInflate.findViewById(R.id.list_result);
        this.mMediaMetadataSectionLayout = (LinearLayout) viewInflate.findViewById(R.id.media_metadata_section);
        this.mDeviceListLayout = (LinearLayout) viewInflate.findViewById(R.id.device_list);
        this.mAppButton = (Button) viewInflate.findViewById(R.id.launch_app_button);
        this.mAppResourceIcon = (ImageView) viewInflate.findViewById(R.id.app_source_icon);
        this.mCastAppLayout = (LinearLayout) viewInflate.findViewById(R.id.cast_app_section);
        this.mHeaderInfo = (LinearLayout) viewInflate.findViewById(R.id.header_info);
        LinearLayout linearLayout = this.mDeviceListLayout;
        if (linearLayout != null) {
            OplusExpMediaOutputAdapter$initView$1 oplusExpMediaOutputAdapter$initView$1 = new OplusExpMediaOutputAdapter$initView$1();
            oplusExpMediaOutputAdapter$initView$1.this$0 = this;
            VarHandle.storeStoreFence();
            linearLayout.addOnAttachStateChangeListener(oplusExpMediaOutputAdapter$initView$1);
        }
        RecyclerView recyclerView = this.mDevicesRecyclerView;
        int i = 1;
        int i2 = 0;
        if (recyclerView != null) {
            LayoutManagerWrapper layoutManagerWrapper = new LayoutManagerWrapper(this.mContext, this.mMediaOutputController);
            layoutManagerWrapper.setAutoMeasureEnabled(true);
            recyclerView.setLayoutManager(layoutManagerWrapper);
            recyclerView.setAdapter(this.mAdapter);
            recyclerView.setItemAnimator(null);
            recyclerView.setHasFixedSize(false);
        }
        Button button = this.mAppButton;
        if (button != null) {
            OplusExpMediaOutputAdapter$initView$3 oplusExpMediaOutputAdapter$initView$3 = new OplusExpMediaOutputAdapter$initView$3(i2);
            oplusExpMediaOutputAdapter$initView$3.this$0 = this;
            VarHandle.storeStoreFence();
            button.setOnClickListener(oplusExpMediaOutputAdapter$initView$3);
        }
        LinearLayout linearLayout2 = this.mMediaMetadataSectionLayout;
        if (linearLayout2 != null) {
            OplusExpMediaOutputAdapter$initView$3 oplusExpMediaOutputAdapter$initView$32 = new OplusExpMediaOutputAdapter$initView$3(i);
            oplusExpMediaOutputAdapter$initView$32.this$0 = this;
            VarHandle.storeStoreFence();
            linearLayout2.setOnClickListener(oplusExpMediaOutputAdapter$initView$32);
        }
        refresh(false);
        return viewInflate;
    }

    @Override // com.android.systemui.plugins.qs.DetailAdapter
    public DetailAdapter.DetailHeightType getDetailHeightType() {
        return DetailAdapter.DetailHeightType.IMMUTABLE_ONE;
    }

    @Override // com.android.systemui.plugins.qs.DetailAdapter
    public int getMetricsCategory() {
        return 1657;
    }

    @Override // com.android.systemui.plugins.qs.DetailAdapter
    public OplusQsDialogSupply getQSDialogSupply() {
        return OplusQsDialogSupplyExportApi.INSTANCE;
    }

    @Override // com.android.systemui.plugins.qs.DetailAdapter
    public String getTag() {
        return "MediaOutput";
    }

    @Override // com.android.systemui.plugins.qs.DetailAdapter
    public CharSequence getTitle() {
        return this.mContext.getString(R.string.qs_media_out_switch);
    }

    @Override // com.android.systemui.plugins.qs.DetailAdapter
    public final boolean hasFooter() {
        return true;
    }

    @Override // com.android.systemui.plugins.qs.DetailAdapter
    public final boolean hasHeader() {
        return false;
    }

    @Override // com.android.systemui.plugins.qs.DetailAdapter
    public final void onShow() {
        onStart();
    }

    @Override // com.oplus.systemui.common.dialog.OplusThemeSystemUiDialog.ILifeCycleCallback
    public final void onStart() {
        MediaSwitchingController.Callback callback = this.mDeviceCallback;
        if (callback != null) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
                Log.d("SystemUi--QuickSettings", "OplusExpMediaOutputAdapter-->onStart mMediaOutputController start callback.");
            }
            this.mMediaOutputController.start(callback);
        }
        this.mVolumeController.addCallback(this.mVolumeCallback, (Handler) Dependency.sDependency.getDependencyInner(Dependency.MAIN_HANDLER));
    }

    @Override // com.oplus.systemui.common.dialog.OplusThemeSystemUiDialog.ILifeCycleCallback
    public final void onStop() {
        this.mMediaOutputController.stop();
        this.mVolumeController.removeCallback(this.mVolumeCallback);
    }

    public final void refresh(boolean z) throws Resources.NotFoundException {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
            OplusLockIconView$$ExternalSyntheticOutline0.m("refresh: ", "OplusExpMediaOutputAdapter-->", "SystemUi--QuickSettings", z);
        }
        if (this.mMediaOutputController.isRefreshing()) {
            return;
        }
        this.mMediaOutputController.setRefreshing(true);
        IconCompat headerIcon = this.mMediaOutputController.getHeaderIcon();
        Drawable notificationSmallIcon = this.mMediaOutputController.getNotificationSmallIcon();
        if (headerIcon != null) {
            Icon icon$1 = headerIcon.toIcon$1();
            if (icon$1.getType() == 1 || icon$1.getType() == 5) {
                Executor executor = (Executor) Dependency.sDependency.getDependencyInner(Dependency.BACKGROUND_EXECUTOR);
                OplusExpMediaOutputAdapter$refreshHeaderIcon$1 oplusExpMediaOutputAdapter$refreshHeaderIcon$1 = new OplusExpMediaOutputAdapter$refreshHeaderIcon$1();
                oplusExpMediaOutputAdapter$refreshHeaderIcon$1.this$0 = this;
                oplusExpMediaOutputAdapter$refreshHeaderIcon$1.$icon = icon$1;
                VarHandle.storeStoreFence();
                executor.execute(oplusExpMediaOutputAdapter$refreshHeaderIcon$1);
            }
            ImageView imageView = this.mHeaderIcon;
            if (imageView != null) {
                imageView.setVisibility(0);
            }
            ImageView imageView2 = this.mHeaderIcon;
            if (imageView2 != null) {
                imageView2.setImageIcon(icon$1);
            }
        } else {
            ImageView imageView3 = this.mHeaderIcon;
            if (imageView3 != null) {
                imageView3.setVisibility(8);
            }
        }
        ImageView imageView4 = this.mAppResourceIcon;
        boolean z2 = this.mIncludePlaybackAndAppMetadata;
        if (imageView4 != null) {
            if (!z2) {
                imageView4.setVisibility(8);
            } else if (notificationSmallIcon != null) {
                imageView4.setImageDrawable(notificationSmallIcon);
                imageView4.setVisibility(0);
            } else {
                Drawable appSourceIconFromPackage = this.mMediaOutputController.getAppSourceIconFromPackage();
                if (appSourceIconFromPackage != null) {
                    imageView4.setImageDrawable(appSourceIconFromPackage);
                    imageView4.setVisibility(0);
                } else {
                    imageView4.setVisibility(8);
                }
            }
        }
        ImageView imageView5 = this.mHeaderIcon;
        if (imageView5 != null && imageView5.getVisibility() == 0) {
            int dimensionPixelSize = this.mContext.getResources().getDimensionPixelSize(R.dimen.media_output_dialog_header_album_icon_size);
            ImageView imageView6 = this.mHeaderIcon;
            if (imageView6 != null) {
                imageView6.setLayoutParams(new LinearLayout.LayoutParams(dimensionPixelSize, dimensionPixelSize));
            }
        }
        Button button = this.mAppButton;
        if (button != null) {
            button.setText(this.mMediaOutputController.getAppSourceName());
        }
        TextView textView = this.mHeaderTitle;
        if (z2) {
            if (textView != null) {
                textView.setText(this.mMediaOutputController.getHeaderTitle());
            }
            CharSequence headerSubTitle = this.mMediaOutputController.getHeaderSubTitle();
            boolean zIsEmpty = TextUtils.isEmpty(headerSubTitle);
            TextView textView2 = this.mHeaderSubtitle;
            if (zIsEmpty) {
                if (textView2 != null) {
                    textView2.setVisibility(8);
                }
                ImageView imageView7 = this.mAppResourceIcon;
                if (imageView7 != null) {
                    imageView7.setVisibility(8);
                }
                TextView textView3 = this.mHeaderTitle;
                if (textView3 != null) {
                    textView3.setGravity(8388627);
                }
                LinearLayout linearLayout = this.mHeaderInfo;
                if (linearLayout != null) {
                    linearLayout.setPadding(0, 0, 0, 0);
                }
            } else {
                if (textView2 != null) {
                    textView2.setVisibility(0);
                }
                TextView textView4 = this.mHeaderSubtitle;
                if (textView4 != null) {
                    textView4.setText(headerSubTitle);
                }
                TextView textView5 = this.mHeaderTitle;
                if (textView5 != null) {
                    textView5.setGravity(0);
                }
                int dimensionPixelSize2 = this.mContext.getResources().getDimensionPixelSize(R.dimen.qs_tile_exp_media_output_gap_start);
                LinearLayout linearLayout2 = this.mHeaderInfo;
                if (linearLayout2 != null) {
                    linearLayout2.setPaddingRelative(dimensionPixelSize2, 0, 0, 0);
                }
            }
            Context context = this.mContext;
            int i = OplusQSDetail.$r8$clinit;
            if (QsColorUtil.isNeedDarkThemeColor(context, false)) {
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
                    Log.d("SystemUi--QuickSettings", "OplusExpMediaOutputAdapter-->refreshHeaderTitle: update text color when in night split mode.");
                }
                TextView textView6 = this.mHeaderTitle;
                if (textView6 != null) {
                    textView6.setTextColor(this.mContext.getColor(R.color.status_bar_qs_detail_title_text_color_night));
                }
                TextView textView7 = this.mHeaderSubtitle;
                if (textView7 != null) {
                    textView7.setTextColor(this.mContext.getColor(R.color.status_bar_qs_detail_sub_title_text_color_night));
                }
            }
        } else {
            if (textView != null) {
                textView.setVisibility(8);
            }
            TextView textView8 = this.mHeaderSubtitle;
            if (textView8 != null) {
                textView8.setVisibility(8);
            }
        }
        LinearLayout linearLayout3 = this.mCastAppLayout;
        if (linearLayout3 != null) {
            linearLayout3.setVisibility(8);
        }
        TextView textView9 = this.mStopButton;
        if (textView9 != null) {
            textView9.setVisibility(getStopButtonVisibility());
            textView9.setEnabled(true);
            textView9.setText(getStopButtonText());
            OplusExpMediaOutputAdapter$initView$3 oplusExpMediaOutputAdapter$initView$3 = new OplusExpMediaOutputAdapter$initView$3(2);
            oplusExpMediaOutputAdapter$initView$3.this$0 = this;
            VarHandle.storeStoreFence();
            textView9.setOnClickListener(oplusExpMediaOutputAdapter$initView$3);
        }
        OplusExpMediaOutputAdapterLegacy oplusExpMediaOutputAdapterLegacy = this.mAdapter;
        if (oplusExpMediaOutputAdapterLegacy != null) {
            if (oplusExpMediaOutputAdapterLegacy.mIsDragging) {
                this.mMediaOutputController.refreshDataSetIfNeeded();
            } else {
                int currentActivePosition = oplusExpMediaOutputAdapterLegacy.getCurrentActivePosition();
                if (z || currentActivePosition < 0 || currentActivePosition >= oplusExpMediaOutputAdapterLegacy.getItemCount()) {
                    if (z && currentActivePosition < 0) {
                        oplusExpMediaOutputAdapterLegacy.getCurrentVolumeLevel();
                    }
                    oplusExpMediaOutputAdapterLegacy.updateItems();
                } else {
                    oplusExpMediaOutputAdapterLegacy.notifyItemChanged(currentActivePosition);
                }
            }
        }
        this.mMediaOutputController.setRefreshing(false);
    }

    public final void setCurrentVolumeLevel(int i) {
        OplusExpMediaOutputAdapterLegacy oplusExpMediaOutputAdapterLegacy = this.mAdapter;
        if (oplusExpMediaOutputAdapterLegacy != null) {
            oplusExpMediaOutputAdapterLegacy.setCurrentVolumeLevel(i);
        }
    }

    @Override // com.android.systemui.plugins.qs.DetailAdapter
    public void setDetailSettingsButton(TextView textView) {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
            Log.d("SystemUi--QuickSettings", "OplusExpMediaOutputAdapter-->".concat("setDetailSettingsButton: " + textView));
        }
        this.mStopButton = textView;
        if (textView != null) {
            textView.setVisibility(getStopButtonVisibility());
            textView.setEnabled(true);
            textView.setText(getStopButtonText());
            OplusExpMediaOutputAdapter$initView$3 oplusExpMediaOutputAdapter$initView$3 = new OplusExpMediaOutputAdapter$initView$3(3);
            oplusExpMediaOutputAdapter$initView$3.this$0 = this;
            VarHandle.storeStoreFence();
            textView.setOnClickListener(oplusExpMediaOutputAdapter$initView$3);
        }
    }

    public final void setDeviceCallback(MediaSwitchingController.Callback callback) {
        this.mDeviceCallback = callback;
    }
}
