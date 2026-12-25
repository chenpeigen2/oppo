package com.android.systemui.media.dialog;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Typeface;
import android.graphics.drawable.AnimatedVectorDrawable;
import android.graphics.drawable.Drawable;
import android.text.BidiFormatter;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import androidx.compose.foundation.text.input.TextFieldBuffer$$ExternalSyntheticOutline0;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1;
import androidx.recyclerview.widget.RecyclerView;
import androidx.window.area.WindowAreaControllerImpl$RearDisplayPresentationSessionConsumer$$ExternalSyntheticOutline0;
import com.android.settingslib.media.InputMediaDevice;
import com.android.settingslib.media.MediaDevice;
import com.android.systemui.R;
import com.android.systemui.media.dialog.MediaItem;
import com.android.systemui.media.dialog.MediaOutputAdapterBase;
import com.google.android.material.slider.Slider;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class MediaOutputAdapter extends MediaOutputAdapterBase {
    public static final Companion Companion = new Companion();
    private static final String TAG = "MediaOutputAdapter";

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class ColorTheme {
        private final MediaOutputColorScheme colorScheme;
        public final int containerRestrictedVolumeBackground;
        public final float contentAlpha;
        public final int iconColor;
        public final int sliderActiveColor;
        public final int sliderActiveIconColor;
        public final int sliderInactiveColor;
        public final int sliderInactiveIconColor;
        public final int statusIconColor;
        public final int subtitleColor;
        public final int titleColor;

        public ColorTheme(MediaOutputAdapter mediaOutputAdapter, boolean z, float f) {
            this.contentAlpha = f;
            MediaOutputColorScheme colorScheme = mediaOutputAdapter.getMController().getColorScheme();
            this.colorScheme = colorScheme;
            boolean zIsExpandedAudioTileDetailsFeatureEnabled = mediaOutputAdapter.getMController().isExpandedAudioTileDetailsFeatureEnabled();
            this.titleColor = (zIsExpandedAudioTileDetailsFeatureEnabled || !z) ? colorScheme.getOnSurface() : colorScheme.getOnPrimary();
            this.subtitleColor = (zIsExpandedAudioTileDetailsFeatureEnabled || !z) ? colorScheme.getOnSurfaceVariant() : colorScheme.getOnPrimary();
            this.iconColor = (zIsExpandedAudioTileDetailsFeatureEnabled || !z) ? colorScheme.getOnSurface() : colorScheme.getOnPrimary();
            this.statusIconColor = (zIsExpandedAudioTileDetailsFeatureEnabled || !z) ? colorScheme.getOnSurfaceVariant() : colorScheme.getOnPrimary();
            this.sliderActiveColor = colorScheme.getPrimary();
            this.sliderActiveIconColor = colorScheme.getOnPrimary();
            this.sliderInactiveColor = colorScheme.getSecondaryContainer();
            this.sliderInactiveIconColor = colorScheme.getOnSurface();
            this.containerRestrictedVolumeBackground = colorScheme.getPrimary();
        }

        public final int getContainerRestrictedVolumeBackground() {
            return this.containerRestrictedVolumeBackground;
        }

        public final float getContentAlpha() {
            return this.contentAlpha;
        }

        public final int getIconColor() {
            return this.iconColor;
        }

        public final int getSliderActiveColor() {
            return this.sliderActiveColor;
        }

        public final int getSliderActiveIconColor() {
            return this.sliderActiveIconColor;
        }

        public final int getSliderInactiveColor() {
            return this.sliderInactiveColor;
        }

        public final int getSliderInactiveIconColor() {
            return this.sliderInactiveIconColor;
        }

        public final int getStatusIconColor() {
            return this.statusIconColor;
        }

        public final int getSubtitleColor() {
            return this.subtitleColor;
        }

        public final int getTitleColor() {
            return this.titleColor;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class MediaDeviceViewHolder extends MediaOutputAdapterBase.MediaDeviceViewHolderBase {
        public static final /* synthetic */ int $r8$clinit = 0;
        public final float mActivePadding;
        private final Drawable mButtonRippleBackground;
        public final float mDisabledContentAlpha;
        private final View mDivider;
        private final Drawable mFixedVolumeContentBackground;
        private final ImageButton mGroupButton;
        public final float mInactivePadding;
        private final LinearLayout mItemLayout;
        public int mLatestUpdateVolume;
        private final ProgressBar mLoadingIndicator;
        private final LinearLayout mMainContent;
        private final ImageButton mOngoingSessionButton;
        private Slider mSlider;
        private final ImageView mStatusIcon;
        private final TextView mSubTitleText;
        private final ImageView mTitleIcon;
        private final TextView mTitleText;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public abstract /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[MediaOutputAdapterBase.ConnectionState.values().length];
                try {
                    MediaOutputAdapterBase.ConnectionState connectionState = MediaOutputAdapterBase.ConnectionState.CONNECTED;
                    iArr[0] = 1;
                } catch (NoSuchFieldError unused) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        public MediaDeviceViewHolder(View view, Context context) {
            super(view, context);
            this.mMainContent = (LinearLayout) view.requireViewById(R.id.main_content);
            this.mItemLayout = (LinearLayout) view.requireViewById(R.id.item_layout);
            this.mTitleText = (TextView) view.requireViewById(R.id.title);
            this.mSubTitleText = (TextView) view.requireViewById(R.id.subtitle);
            this.mTitleIcon = (ImageView) view.requireViewById(R.id.title_icon);
            this.mLoadingIndicator = (ProgressBar) view.requireViewById(R.id.loading_indicator);
            this.mStatusIcon = (ImageView) view.requireViewById(R.id.status_icon);
            this.mGroupButton = (ImageButton) view.requireViewById(R.id.group_button);
            this.mDivider = view.requireViewById(R.id.divider);
            this.mOngoingSessionButton = (ImageButton) view.requireViewById(R.id.ongoing_session_button);
            this.mSlider = (Slider) view.requireViewById(R.id.volume_seekbar);
            this.mLatestUpdateVolume = -1;
            this.mInactivePadding = getMContext().getResources().getDimension(R.dimen.media_output_item_content_vertical_margin);
            this.mActivePadding = getMContext().getResources().getDimension(R.dimen.media_output_item_content_vertical_margin_active);
            this.mDisabledContentAlpha = getMContext().getResources().getFloat(R.dimen.media_output_item_disabled_alpha);
            this.mButtonRippleBackground = AppCompatResources.getDrawable(getMContext(), R.drawable.media_output_dialog_item_button_ripple);
            this.mFixedVolumeContentBackground = AppCompatResources.getDrawable(getMContext(), R.drawable.media_output_dialog_item_fixed_volume_background);
        }

        public static /* synthetic */ void getMDivider$annotations() {
        }

        public static /* synthetic */ void getMGroupButton$annotations() {
        }

        public static /* synthetic */ void getMItemLayout$annotations() {
        }

        public static /* synthetic */ void getMLoadingIndicator$annotations() {
        }

        public static /* synthetic */ void getMMainContent$annotations() {
        }

        public static /* synthetic */ void getMOngoingSessionButton$annotations() {
        }

        public static /* synthetic */ void getMSlider$annotations() {
        }

        public static /* synthetic */ void getMStatusIcon$annotations() {
        }

        public static /* synthetic */ void getMSubTitleText$annotations() {
        }

        public static /* synthetic */ void getMTitleIcon$annotations() {
        }

        public static /* synthetic */ void getMTitleText$annotations() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final String getSliderStateDescription() {
            return getMContext().getString(R.string.media_output_dialog_volume_percentage, Integer.valueOf((int) ((this.mSlider.getValue() * 100.0f) / this.mSlider.getValueTo())));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void setLatestVolumeRequest(int i) {
            this.mLatestUpdateVolume = i;
        }

        @Override // com.android.systemui.media.dialog.MediaOutputAdapterBase.MediaDeviceViewHolderBase
        public final void disableSeekBar() {
            this.mSlider.setEnabled(false);
        }

        public final View getMDivider() {
            return this.mDivider;
        }

        public final ImageButton getMGroupButton() {
            return this.mGroupButton;
        }

        public final LinearLayout getMItemLayout() {
            return this.mItemLayout;
        }

        public final ProgressBar getMLoadingIndicator() {
            return this.mLoadingIndicator;
        }

        public final LinearLayout getMMainContent() {
            return this.mMainContent;
        }

        public final ImageButton getMOngoingSessionButton() {
            return this.mOngoingSessionButton;
        }

        public final Slider getMSlider() {
            return this.mSlider;
        }

        public final ImageView getMStatusIcon() {
            return this.mStatusIcon;
        }

        public final TextView getMSubTitleText() {
            return this.mSubTitleText;
        }

        public final ImageView getMTitleIcon() {
            return this.mTitleIcon;
        }

        public final TextView getMTitleText() {
            return this.mTitleText;
        }

        public final void initSeekbar(Function1 function1, Function0 function0, Drawable drawable, boolean z, boolean z2, int i, int i2, ColorTheme colorTheme) {
            if (i2 == 0) {
                Log.e(MediaOutputAdapter.TAG, "Invalid maxVolume value");
                return;
            }
            if (i < 0 || i > i2) {
                Log.e(MediaOutputAdapter.TAG, "currentVolume must be between 0 and " + i2 + ", actual: " + i);
                return;
            }
            this.mSlider.setClickable(false);
            this.mSlider.setEnabled(z2);
            this.mSlider.setValueFrom(0.0f);
            this.mSlider.setValueTo(i2);
            this.mSlider.setStepSize(1.0f);
            this.mSlider.setThumbTintList(ColorStateList.valueOf(colorTheme.getSliderActiveColor()));
            this.mSlider.setTrackActiveTintList(ColorStateList.valueOf(colorTheme.getSliderActiveColor()));
            this.mSlider.setTrackInactiveTintList(ColorStateList.valueOf(colorTheme.getSliderInactiveColor()));
            this.mSlider.setTrackIconActiveColor(ColorStateList.valueOf(colorTheme.getSliderActiveIconColor()));
            this.mSlider.setTrackIconInactiveColor(ColorStateList.valueOf(colorTheme.getSliderInactiveIconColor()));
            Drawable drawable2 = AppCompatResources.getDrawable(getMContext(), z ? R.drawable.ic_mic_off : R.drawable.media_output_icon_volume_off);
            if (i == this.mLatestUpdateVolume) {
                this.mLatestUpdateVolume = -1;
            }
            MediaOutputAdapter mediaOutputAdapter = MediaOutputAdapter.this;
            if (!mediaOutputAdapter.mIsDragging && this.mLatestUpdateVolume == -1) {
                this.mSlider.setValue(i);
                updateSliderIconsVisibility(drawable, drawable2, i);
                this.mSlider.setStateDescription(getSliderStateDescription());
            }
            this.mSlider.changeListeners.clear();
            Slider slider = this.mSlider;
            MediaOutputAdapter$MediaDeviceViewHolder$initSeekbar$2 mediaOutputAdapter$MediaDeviceViewHolder$initSeekbar$2 = new MediaOutputAdapter$MediaDeviceViewHolder$initSeekbar$2();
            mediaOutputAdapter$MediaDeviceViewHolder$initSeekbar$2.this$0 = this;
            mediaOutputAdapter$MediaDeviceViewHolder$initSeekbar$2.$deviceDrawable = drawable;
            mediaOutputAdapter$MediaDeviceViewHolder$initSeekbar$2.$muteDrawable = drawable2;
            mediaOutputAdapter$MediaDeviceViewHolder$initSeekbar$2.$currentVolume = i;
            mediaOutputAdapter$MediaDeviceViewHolder$initSeekbar$2.$volumeChangeCallback = function1;
            VarHandle.storeStoreFence();
            slider.changeListeners.add(mediaOutputAdapter$MediaDeviceViewHolder$initSeekbar$2);
            this.mSlider.touchListeners.clear();
            Slider slider2 = this.mSlider;
            MediaOutputAdapter$MediaDeviceViewHolder$initSeekbar$3 mediaOutputAdapter$MediaDeviceViewHolder$initSeekbar$3 = new MediaOutputAdapter$MediaDeviceViewHolder$initSeekbar$3();
            mediaOutputAdapter$MediaDeviceViewHolder$initSeekbar$3.this$0 = mediaOutputAdapter;
            mediaOutputAdapter$MediaDeviceViewHolder$initSeekbar$3.$settleCallback = function0;
            VarHandle.storeStoreFence();
            slider2.touchListeners.add(mediaOutputAdapter$MediaDeviceViewHolder$initSeekbar$3);
        }

        public final void onBindDevice(MediaItem.DeviceMediaItem deviceMediaItem, int i) {
            resetViewState();
            renderItem(deviceMediaItem, i);
        }

        public final void onBindDeviceGroup() {
            resetViewState();
            this.mTitleIcon.setVisibility(8);
            MediaOutputAdapter mediaOutputAdapter = MediaOutputAdapter.this;
            ColorTheme colorTheme = new ColorTheme(mediaOutputAdapter, false, 1.0f);
            this.mItemLayout.setBackgroundColor(mediaOutputAdapter.getMController().getColorScheme().getSurfaceContainer());
            CharSequence sessionName = mediaOutputAdapter.getMController().getSessionName();
            if (sessionName == null) {
                sessionName = getMContext().getString(R.string.media_output_dialog_group);
            }
            updateTitle(sessionName, MediaOutputAdapterBase.ConnectionState.CONNECTED, colorTheme);
            this.mSlider.setVisibility(0);
            LinearLayout linearLayout = this.mMainContent;
            int i = (int) this.mActivePadding;
            linearLayout.setPadding(0, i, 0, i);
            Drawable drawable = AppCompatResources.getDrawable(getMContext(), R.drawable.ic_media_group_device);
            MediaOutputAdapter$MediaDeviceViewHolder$$ExternalSyntheticLambda0 mediaOutputAdapter$MediaDeviceViewHolder$$ExternalSyntheticLambda0 = new MediaOutputAdapter$MediaDeviceViewHolder$$ExternalSyntheticLambda0();
            mediaOutputAdapter$MediaDeviceViewHolder$$ExternalSyntheticLambda0.f$0 = mediaOutputAdapter;
            VarHandle.storeStoreFence();
            initSeekbar(mediaOutputAdapter$MediaDeviceViewHolder$$ExternalSyntheticLambda0, new MediaOutputAdapter$MediaDeviceViewHolder$$ExternalSyntheticLambda3(), drawable, false, true, mediaOutputAdapter.getMController().getSessionVolume(), mediaOutputAdapter.getMController().getSessionVolumeMax(), colorTheme);
        }

        @Override // com.android.systemui.media.dialog.MediaOutputAdapterBase.MediaDeviceViewHolderBase
        public void renderDeviceItem(MediaDevice mediaDevice, MediaOutputAdapterBase.ConnectionState connectionState, boolean z, MediaOutputAdapterBase.GroupStatus groupStatus, MediaOutputAdapterBase.OngoingSessionStatus ongoingSessionStatus, View.OnClickListener onClickListener, boolean z2, String str, Drawable drawable) {
            boolean z3;
            MediaOutputAdapter mediaOutputAdapter;
            boolean z4;
            int i;
            MediaOutputAdapterBase.ConnectionState connectionState2 = MediaOutputAdapterBase.ConnectionState.CONNECTED;
            boolean z5 = connectionState == connectionState2 && z;
            float f = z2 ? this.mDisabledContentAlpha : 1.0f;
            MediaOutputAdapter mediaOutputAdapter2 = MediaOutputAdapter.this;
            ColorTheme colorTheme = new ColorTheme(mediaOutputAdapter2, z5, f);
            this.mItemLayout.setBackgroundColor(mediaOutputAdapter2.getMController().getColorScheme().getSurfaceContainer());
            updateTitle(mediaDevice.getName(), connectionState, colorTheme);
            if (connectionState != connectionState2 || z) {
                this.mTitleIcon.setImageTintList(ColorStateList.valueOf(colorTheme.getIconColor()));
                this.mTitleIcon.setImageDrawable(mediaOutputAdapter2.getMController().getDeviceIconDrawable(mediaDevice));
                this.mTitleIcon.setVisibility(0);
                this.mTitleIcon.setAlpha(colorTheme.getContentAlpha());
            } else {
                this.mTitleIcon.setVisibility(8);
            }
            if (str == null || str.length() == 0) {
                this.mSubTitleText.setVisibility(8);
            } else {
                this.mSubTitleText.setText(str);
                this.mSubTitleText.setTextColor(colorTheme.getSubtitleColor());
                this.mSubTitleText.setAlpha(colorTheme.getContentAlpha());
                this.mSubTitleText.setVisibility(0);
            }
            if (connectionState != connectionState2 || z) {
                z3 = z5;
                mediaOutputAdapter = mediaOutputAdapter2;
                updateLayoutForSlider(false);
            } else {
                updateLayoutForSlider(true);
                MediaOutputAdapter$MediaDeviceViewHolder$$ExternalSyntheticLambda1 mediaOutputAdapter$MediaDeviceViewHolder$$ExternalSyntheticLambda1 = new MediaOutputAdapter$MediaDeviceViewHolder$$ExternalSyntheticLambda1();
                mediaOutputAdapter$MediaDeviceViewHolder$$ExternalSyntheticLambda1.f$0 = mediaOutputAdapter2;
                mediaOutputAdapter$MediaDeviceViewHolder$$ExternalSyntheticLambda1.f$1 = mediaDevice;
                VarHandle.storeStoreFence();
                MediaOutputAdapter$MediaDeviceViewHolder$$ExternalSyntheticLambda2 mediaOutputAdapter$MediaDeviceViewHolder$$ExternalSyntheticLambda2 = new MediaOutputAdapter$MediaDeviceViewHolder$$ExternalSyntheticLambda2();
                mediaOutputAdapter$MediaDeviceViewHolder$$ExternalSyntheticLambda2.f$0 = mediaOutputAdapter2;
                mediaOutputAdapter$MediaDeviceViewHolder$$ExternalSyntheticLambda2.f$1 = mediaDevice;
                VarHandle.storeStoreFence();
                z3 = z5;
                mediaOutputAdapter = mediaOutputAdapter2;
                initSeekbar(mediaOutputAdapter$MediaDeviceViewHolder$$ExternalSyntheticLambda1, mediaOutputAdapter$MediaDeviceViewHolder$$ExternalSyntheticLambda2, mediaOutputAdapter2.getMController().getDeviceIconDrawable(mediaDevice), mediaDevice instanceof InputMediaDevice, mediaOutputAdapter2.getMController().isVolumeControlEnabled(mediaDevice), mediaDevice.getCurrentVolume(), mediaDevice.getMaxVolume(), colorTheme);
            }
            if (ongoingSessionStatus != null) {
                this.mOngoingSessionButton.setVisibility(0);
                int i2 = ongoingSessionStatus.getHost() ? R.drawable.media_output_status_edit_session : R.drawable.ic_sound_bars_anim;
                ImageButton imageButton = this.mOngoingSessionButton;
                MediaOutputAdapter$MediaDeviceViewHolder$updateOngoingSessionButton$1 mediaOutputAdapter$MediaDeviceViewHolder$updateOngoingSessionButton$1 = new MediaOutputAdapter$MediaDeviceViewHolder$updateOngoingSessionButton$1();
                mediaOutputAdapter$MediaDeviceViewHolder$updateOngoingSessionButton$1.this$0 = mediaOutputAdapter;
                mediaOutputAdapter$MediaDeviceViewHolder$updateOngoingSessionButton$1.$device = mediaDevice;
                VarHandle.storeStoreFence();
                imageButton.setOnClickListener(mediaOutputAdapter$MediaDeviceViewHolder$updateOngoingSessionButton$1);
                Drawable drawable2 = AppCompatResources.getDrawable(getMContext(), i2);
                this.mOngoingSessionButton.setImageDrawable(drawable2);
                this.mOngoingSessionButton.setImageTintList(ColorStateList.valueOf(colorTheme.getIconColor()));
                if (drawable2 instanceof AnimatedVectorDrawable) {
                    ((AnimatedVectorDrawable) drawable2).start();
                }
                z4 = true;
            } else {
                z4 = false;
            }
            if (groupStatus != null && (!groupStatus.getSelected() || groupStatus.getDeselectable())) {
                this.mGroupButton.setVisibility(0);
                this.mGroupButton.setContentDescription(getMContext().getString(groupStatus.getSelected() ? R.string.accessibility_remove_device_from_group_with_name : R.string.accessibility_add_device_to_group_with_name, BidiFormatter.getInstance().unicodeWrap(mediaDevice.getName())));
                this.mGroupButton.setImageResource(groupStatus.getSelected() ? R.drawable.ic_check_circle_filled : R.drawable.ic_add_circle_rounded);
                ImageButton imageButton2 = this.mGroupButton;
                MediaOutputAdapter$MediaDeviceViewHolder$updateGroupButton$1 mediaOutputAdapter$MediaDeviceViewHolder$updateGroupButton$1 = new MediaOutputAdapter$MediaDeviceViewHolder$updateGroupButton$1();
                mediaOutputAdapter$MediaDeviceViewHolder$updateGroupButton$1.this$0 = this;
                mediaOutputAdapter$MediaDeviceViewHolder$updateGroupButton$1.$groupStatus = groupStatus;
                mediaOutputAdapter$MediaDeviceViewHolder$updateGroupButton$1.$device = mediaDevice;
                VarHandle.storeStoreFence();
                imageButton2.setOnClickListener(mediaOutputAdapter$MediaDeviceViewHolder$updateGroupButton$1);
                this.mGroupButton.setImageTintList(ColorStateList.valueOf(colorTheme.getIconColor()));
                z4 = true;
            }
            this.mDivider.setVisibility((z4 && connectionState == MediaOutputAdapterBase.ConnectionState.DISCONNECTED) ? 0 : 8);
            this.mDivider.setBackgroundColor(mediaOutputAdapter.getMController().getColorScheme().getOutline());
            MediaOutputAdapterBase.ConnectionState connectionState3 = MediaOutputAdapterBase.ConnectionState.CONNECTING;
            ProgressBar progressBar = this.mLoadingIndicator;
            if (connectionState == connectionState3) {
                progressBar.setVisibility(0);
                this.mLoadingIndicator.getIndeterminateDrawable().setTintList(ColorStateList.valueOf(colorTheme.getStatusIconColor()));
                i = 8;
            } else {
                i = 8;
                progressBar.setVisibility(8);
            }
            ImageView imageView = this.mStatusIcon;
            if (drawable == null) {
                imageView.setVisibility(i);
            } else {
                imageView.setImageDrawable(drawable);
                this.mStatusIcon.setAlpha(colorTheme.getContentAlpha());
                this.mStatusIcon.setImageTintList(ColorStateList.valueOf(colorTheme.getStatusIconColor()));
                this.mStatusIcon.setVisibility(0);
            }
            LinearLayout linearLayout = this.mMainContent;
            if (z3) {
                linearLayout.setBackgroundTintList(ColorStateList.valueOf(colorTheme.getContainerRestrictedVolumeBackground()));
                this.mMainContent.setBackground(this.mFixedVolumeContentBackground);
            } else {
                linearLayout.setBackgroundTintList(null);
                this.mMainContent.setBackground(this.mButtonRippleBackground);
            }
            this.mMainContent.setOnClickListener(onClickListener);
            if (onClickListener == null) {
                this.mMainContent.setClickable(false);
            }
            this.mMainContent.setStateDescription(WhenMappings.$EnumSwitchMapping$0[connectionState.ordinal()] == 1 ? getMContext().getString(R.string.media_output_item_connected_state) : null);
        }

        public final void resetViewState() {
            this.mItemLayout.setVisibility(0);
            this.mGroupButton.setVisibility(8);
            this.mOngoingSessionButton.setVisibility(8);
            this.mStatusIcon.setVisibility(8);
            this.mLoadingIndicator.setVisibility(8);
            this.mDivider.setVisibility(8);
            this.mSubTitleText.setVisibility(8);
            this.mMainContent.setOnClickListener(null);
            this.mMainContent.setClickable(false);
        }

        public final void setMSlider(Slider slider) {
            this.mSlider = slider;
        }

        public final void updateLayoutForSlider(boolean z) {
            int i = (int) (z ? this.mActivePadding : this.mInactivePadding);
            this.mMainContent.setPadding(0, i, 0, i);
            this.mSlider.setVisibility(z ? 0 : 8);
            this.mSlider.setAlpha(z ? 1.0f : 0.0f);
        }

        public final void updateSliderIconsVisibility(Drawable drawable, Drawable drawable2, int i) {
            Slider slider = this.mSlider;
            if (i != 0) {
                drawable2 = drawable;
            }
            slider.setTrackIconInactiveEnd(drawable2);
            Slider slider2 = this.mSlider;
            if (i != ((int) slider2.getValueTo())) {
                drawable = null;
            }
            slider2.setTrackIconActiveEnd(drawable);
        }

        public final void updateTitle(CharSequence charSequence, MediaOutputAdapterBase.ConnectionState connectionState, ColorTheme colorTheme) {
            this.mTitleText.setText(charSequence);
            this.mTitleText.setTypeface(Typeface.create(connectionState == MediaOutputAdapterBase.ConnectionState.CONNECTED ? "variable-title-medium-emphasized" : "variable-title-small", 0));
            this.mTitleText.setTextColor(colorTheme.getTitleColor());
            this.mTitleText.setAlpha(colorTheme.getContentAlpha());
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class MediaGroupDividerViewHolder extends RecyclerView.ViewHolder {
        private final Context mContext;
        private final ViewGroup mExpandButton;
        private final ImageView mExpandButtonIcon;
        private final ViewGroup mItemLayout;
        private final TextView mTitleText;
        private final View mTopSeparator;

        public MediaGroupDividerViewHolder(View view, Context context) {
            super(view);
            this.mContext = context;
            this.mItemLayout = (ViewGroup) view.requireViewById(R.id.item_layout);
            this.mTopSeparator = view.requireViewById(R.id.top_separator);
            this.mTitleText = (TextView) view.requireViewById(R.id.title);
            this.mExpandButton = (ViewGroup) view.requireViewById(R.id.expand_button);
            this.mExpandButtonIcon = (ImageView) view.requireViewById(R.id.expand_button_icon);
        }

        public static /* synthetic */ void getMExpandButton$annotations() {
        }

        public final Context getMContext() {
            return this.mContext;
        }

        public final ViewGroup getMExpandButton() {
            return this.mExpandButton;
        }

        public final void onBind(String str, boolean z, boolean z2) {
            this.mTitleText.setText(str);
            TextView textView = this.mTitleText;
            MediaOutputAdapter mediaOutputAdapter = MediaOutputAdapter.this;
            textView.setTextColor(mediaOutputAdapter.getMController().getColorScheme().getPrimary());
            View view = this.mTopSeparator;
            if (z2) {
                view.setVisibility(0);
                this.mTopSeparator.setBackgroundColor(mediaOutputAdapter.getMController().getColorScheme().getOutlineVariant());
            } else {
                view.setVisibility(8);
            }
            this.mItemLayout.setBackgroundColor(mediaOutputAdapter.getMController().getColorScheme().getSurfaceContainer());
            if (!z) {
                this.mExpandButton.setVisibility(8);
                return;
            }
            boolean zIsGroupListCollapsed = mediaOutputAdapter.getMController().isGroupListCollapsed();
            this.mExpandButtonIcon.setImageDrawable(AppCompatResources.getDrawable(this.mContext, zIsGroupListCollapsed ? R.drawable.ic_expand_more_rounded : R.drawable.ic_expand_less_rounded));
            this.mExpandButton.setContentDescription(this.mContext.getString(zIsGroupListCollapsed ? R.string.accessibility_expand_group : R.string.accessibility_collapse_group));
            this.mExpandButton.setVisibility(0);
            ViewGroup viewGroup = this.mExpandButton;
            MediaOutputAdapter$MediaGroupDividerViewHolder$updateExpandButton$1 mediaOutputAdapter$MediaGroupDividerViewHolder$updateExpandButton$1 = new MediaOutputAdapter$MediaGroupDividerViewHolder$updateExpandButton$1();
            mediaOutputAdapter$MediaGroupDividerViewHolder$updateExpandButton$1.this$0 = this;
            VarHandle.storeStoreFence();
            viewGroup.setOnClickListener(mediaOutputAdapter$MediaGroupDividerViewHolder$updateExpandButton$1);
            this.mExpandButtonIcon.setBackgroundTintList(ColorStateList.valueOf(mediaOutputAdapter.getMController().getColorScheme().getOnSurface()).withAlpha(25));
            this.mExpandButtonIcon.setImageTintList(ColorStateList.valueOf(mediaOutputAdapter.getMController().getColorScheme().getOnSurface()));
        }
    }

    public MediaOutputAdapter(MediaSwitchingController mediaSwitchingController) {
        super(mediaSwitchingController);
    }

    public final MediaSwitchingController getController() {
        return getMController();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final long getItemId(int i) {
        int iHashCode;
        if (i >= getMMediaItemList().size()) {
            WindowAreaControllerImpl$RearDisplayPresentationSessionConsumer$$ExternalSyntheticOutline0.m(i, "Item position exceeds list size: ", TAG);
            return -1L;
        }
        MediaItem mediaItem = getMMediaItemList().get(i);
        if (mediaItem instanceof MediaItem.DeviceMediaItem) {
            String id = ((MediaItem.DeviceMediaItem) mediaItem).getMediaDevice().getId();
            if (id == null) {
                return -1L;
            }
            iHashCode = id.hashCode();
        } else {
            if (!(mediaItem instanceof MediaItem.GroupDividerMediaItem)) {
                return mediaItem instanceof MediaItem.DeviceGroupMediaItem ? 2L : -1L;
            }
            iHashCode = ((MediaItem.GroupDividerMediaItem) mediaItem).getTitle().hashCode();
        }
        return iHashCode;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        if (i >= getMMediaItemList().size()) {
            ExifInterface$$ExternalSyntheticOutline1.m(i, "Incorrect position for item type: ", TAG);
            return 1;
        }
        MediaItem mediaItem = getMMediaItemList().get(i);
        if (mediaItem instanceof MediaItem.DeviceMediaItem) {
            return 0;
        }
        return (!(mediaItem instanceof MediaItem.GroupDividerMediaItem) && (mediaItem instanceof MediaItem.DeviceGroupMediaItem)) ? 2 : 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        if (i >= getItemCount()) {
            Path$$ExternalSyntheticBUOutline0.m$1((Object) TextFieldBuffer$$ExternalSyntheticOutline0.m(i, getItemCount(), "Invalid position: ", ", list size: "));
            return;
        }
        MediaItem mediaItem = getMMediaItemList().get(i);
        if (mediaItem instanceof MediaItem.GroupDividerMediaItem) {
            MediaItem.GroupDividerMediaItem groupDividerMediaItem = (MediaItem.GroupDividerMediaItem) mediaItem;
            ((MediaGroupDividerViewHolder) viewHolder).onBind(groupDividerMediaItem.getTitle(), groupDividerMediaItem.isExpandable, groupDividerMediaItem.getHasTopSeparator());
        } else if (mediaItem instanceof MediaItem.DeviceMediaItem) {
            ((MediaDeviceViewHolder) viewHolder).onBindDevice((MediaItem.DeviceMediaItem) mediaItem, i);
        } else if (mediaItem instanceof MediaItem.DeviceGroupMediaItem) {
            ((MediaDeviceViewHolder) viewHolder).onBindDeviceGroup();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        Context context = viewGroup.getContext();
        if (i != 0) {
            if (i == 1) {
                View viewInflate = LayoutInflater.from(context).inflate(R.layout.media_output_list_item_group_divider, viewGroup, false);
                viewInflate.getClass();
                context.getClass();
                return new MediaGroupDividerViewHolder(viewInflate, context);
            }
            if (i != 2) {
                Path$$ExternalSyntheticBUOutline0.m(ListPopupWindow$$ExternalSyntheticOutline0.m(i, "Invalid view type: "));
                return null;
            }
        }
        View viewInflate2 = LayoutInflater.from(context).inflate(R.layout.media_output_list_item_device, viewGroup, false);
        viewInflate2.getClass();
        context.getClass();
        return new MediaDeviceViewHolder(viewInflate2, context);
    }
}
