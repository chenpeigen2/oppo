package com.oplus.systemui.aod.aodclock.off.media;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.media.MediaMetadata;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.systemui.DependencyEx;
import com.android.systemui.R;
import com.android.systemui.media.controls.domain.pipeline.MediaDataManager;
import com.android.systemui.media.controls.shared.model.MediaData;
import com.coui.appcompat.tintimageview.COUITintUtil;
import com.oplus.systemui.aod.aodclock.constant.AodData;
import com.oplus.systemui.aod.aodclock.helper.AodClockHelper;
import com.oplus.systemui.aod.aodclock.helper.NotificationMediaHelper;
import com.oplus.systemui.aod.aodclock.off.date.DateLayout;
import com.oplus.systemui.aod.utils.AodUtils;
import com.oplusos.systemui.aod.mediapanel.AodMediaDataListener;
import com.oplusos.systemui.common.feature.AodFeatureOption;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.ref.WeakReference;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public class AodMediaLayout extends LinearLayout implements MediaDataManager.Listener {
    public final AodMediaDataListener mAodMediaDataListener;
    public final TextView mAuthorView;
    public final TextView mContentView;
    public boolean mHasAddMetadataCallBack;
    public String mMediaAuthor;
    public final ImageView mMediaIcon;
    public MediaMetadata mMediaMetadata;
    public final int mMediaTextColor;
    public String mMediaTitle;
    public MediaVisibleListener mMediaVisibleListener;
    public final LinearLayout mRootView;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes8.dex */
    public final class AodMediaUpdateHandler extends Handler {
        public WeakReference mWeakReference;

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            AodMediaLayout aodMediaLayout = (AodMediaLayout) this.mWeakReference.get();
            if (aodMediaLayout != null) {
                if (LogUtil.getNormalDebug()) {
                    LogUtil.d(LogUtil.TAG_AOD, "AodMediaLayout", "AodMediaUpdateHandler: handleMessage,mMediaDes:" + aodMediaLayout.getMediaDes());
                }
                if (TextUtils.isEmpty(aodMediaLayout.getMediaDes())) {
                    aodMediaLayout.setVisibility(8);
                }
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes8.dex */
    public interface MediaVisibleListener {
    }

    public AodMediaLayout(Context context, AttributeSet attributeSet, int i) throws Resources.NotFoundException {
        super(context, attributeSet, i);
        ((LinearLayout) this).mContext = context;
        setOrientation(1);
        new AodMediaUpdateHandler().mWeakReference = new WeakReference(this);
        this.mAodMediaDataListener = (AodMediaDataListener) DependencyEx.sDependency.getDependency(AodMediaDataListener.class);
        AodFeatureOption.INSTANCE.getClass();
        if (AodFeatureOption.isSupportAod() && AodData.getInstance(context).mAodOptionsMgr.isCurrentAodSwitchEnable() && !AodData.getInstance(((LinearLayout) this).mContext).shouldUseNewRenderMethod() && AodUtils.isShowAodView()) {
            int dimensionPixelSize = getContext().getResources().getDimensionPixelSize(R.dimen.aod_media_icon_size);
            int dimensionPixelSize2 = getContext().getResources().getDimensionPixelSize(R.dimen.aod_media_height);
            if (AodData.getInstance(((LinearLayout) this).mContext).getAodEnableClockOnly() == 1 || AodFeatureOption.isSupportRamLessAod()) {
                super.setVisibility(8);
                return;
            }
            AodClockHelper aodClockHelper = AodClockHelper.getInstance();
            Context context2 = ((LinearLayout) this).mContext;
            aodClockHelper.getClass();
            int textColorForLockScreen = AodClockHelper.getTextColorForLockScreen(context2);
            this.mMediaTextColor = textColorForLockScreen;
            this.mMediaMetadata = NotificationMediaHelper.getInstance().getMediaMetadata();
            LinearLayout linearLayout = new LinearLayout(getContext());
            this.mRootView = linearLayout;
            linearLayout.setOrientation(0);
            this.mRootView.setGravity(1);
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, dimensionPixelSize2);
            layoutParams.gravity = 1;
            this.mRootView.setLayoutParams(layoutParams);
            addView(this.mRootView);
            this.mMediaIcon = new ImageView(getContext());
            LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(dimensionPixelSize, dimensionPixelSize);
            layoutParams2.gravity = 16;
            this.mMediaIcon.setLayoutParams(layoutParams2);
            ImageView imageView = this.mMediaIcon;
            Drawable drawable = getResources().getDrawable(R.drawable.aod_clock_music_icon);
            COUITintUtil.tintDrawable(textColorForLockScreen, drawable);
            imageView.setImageDrawable(drawable);
            this.mRootView.addView(this.mMediaIcon, layoutParams2);
            this.mAuthorView = new TextView(getContext());
            LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-2, -2);
            layoutParams3.setMarginStart(15);
            layoutParams3.gravity = 16;
            this.mAuthorView.setLayoutParams(layoutParams3);
            this.mAuthorView.setGravity(16);
            updateMediaAuthor();
            this.mRootView.addView(this.mAuthorView, layoutParams3);
            this.mContentView = new TextView(getContext());
            LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(-2, -2);
            layoutParams4.setMarginStart(15);
            layoutParams4.gravity = 16;
            this.mContentView.setLayoutParams(layoutParams4);
            this.mContentView.setGravity(16);
            updateMediaContent();
            this.mRootView.addView(this.mContentView, layoutParams4);
            super.setVisibility(this.mMediaMetadata != null ? 0 : 8);
        }
    }

    public String getMediaDes() {
        return null;
    }

    @Override // com.android.systemui.media.controls.domain.pipeline.MediaDataManager.Listener, com.android.systemui.media.controls.domain.pipeline.MediaDataProcessor.Listener
    public /* bridge */ /* synthetic */ void onCurrentActiveMediaChanged(String str, MediaData mediaData) {
        super.onCurrentActiveMediaChanged(str, mediaData);
    }

    @Override // com.android.systemui.media.controls.domain.pipeline.MediaDataManager.Listener, com.android.systemui.media.controls.domain.pipeline.MediaDataProcessor.Listener
    public void onMediaDataLoaded(String str, String str2, MediaData mediaData, boolean z) {
        MediaMetadata metadata = mediaData.getMediaDataEx().getMetadata();
        MediaMetadata mediaMetadata = this.mMediaMetadata;
        if (mediaMetadata == null && metadata == null) {
            LogUtil.i(LogUtil.TAG_AOD, "AodMediaLayout", "onMediaDataLoaded metadata is null");
            return;
        }
        if ((mediaMetadata == null || mediaMetadata.equals(metadata)) && metadata.equals(this.mMediaMetadata)) {
            return;
        }
        this.mMediaMetadata = metadata;
        updateMediaAuthor();
        updateMediaContent();
        if (this.mMediaAuthor == null || this.mMediaTitle == null) {
            LogUtil.w(LogUtil.TAG_AOD, "AodMediaLayout", "onMediaDataLoaded author or title is null, mMediaAuthor " + this.mMediaAuthor + ", mMediaTitle " + this.mMediaTitle);
        }
        setVisibility((metadata == null || (TextUtils.isEmpty(this.mMediaAuthor) && TextUtils.isEmpty(this.mMediaTitle))) ? 8 : 0);
    }

    @Override // com.android.systemui.media.controls.domain.pipeline.MediaDataManager.Listener, com.android.systemui.media.controls.domain.pipeline.MediaDataProcessor.Listener
    public /* bridge */ /* synthetic */ void onMediaDataRemoved(String str, boolean z) {
        super.onMediaDataRemoved(str, z);
    }

    public void setMediaVisibleListener(MediaVisibleListener mediaVisibleListener) {
        this.mMediaVisibleListener = mediaVisibleListener;
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
        MediaVisibleListener mediaVisibleListener = this.mMediaVisibleListener;
        if (mediaVisibleListener != null) {
            DateLayout dateLayout = (DateLayout) mediaVisibleListener;
            AodFeatureOption.INSTANCE.getClass();
            dateLayout.mHasMediaNotification = !AodFeatureOption.isSupportRamLessAod() && NotificationMediaHelper.getInstance().hasMediaSessionNotification();
            boolean z = (dateLayout.getVisibility() == 0 && dateLayout.shouldHideDateLayout()) || (dateLayout.getVisibility() == 8 && !dateLayout.shouldHideDateLayout());
            if (LogUtil.getNormalDebug()) {
                LogUtil.d(LogUtil.TAG_AOD, "DateLayout", KeyguardLogger$$ExternalSyntheticOutline0.m(ListPopupWindow$$ExternalSyntheticOutline0.m(i, "onMediaVisibleChanged, visibility: ", ",mHasMediaNotification:"), dateLayout.mHasMediaNotification, ",isNeedUpdate:", z));
            }
            if (z) {
                dateLayout.initDateLunarView(dateLayout.mContext);
                if (dateLayout.mHasMediaNotification && AodUtils.isShowAodView()) {
                    dateLayout.setVisibility(8);
                    return;
                }
                dateLayout.setVisibility(0);
                if (dateLayout.mLunarTextView != null && AodData.getInstance(dateLayout.mContext).getAodEnableDateMode() != 1) {
                    dateLayout.removeView(dateLayout.mLunarTextView);
                }
                dateLayout.updateDateText();
            }
        }
    }

    public final void updateMediaAuthor() {
        MediaMetadata mediaMetadata = this.mMediaMetadata;
        if (mediaMetadata == null || this.mAuthorView == null) {
            return;
        }
        String string = mediaMetadata.getString("android.media.metadata.ARTIST");
        this.mMediaAuthor = string;
        this.mAuthorView.setText(string);
        this.mAuthorView.setEllipsize(TextUtils.TruncateAt.valueOf("END"));
        this.mAuthorView.setTextSize(1, 14.0f);
        this.mAuthorView.setSingleLine(true);
        this.mAuthorView.setTextColor(this.mMediaTextColor);
    }

    public final void updateMediaContent() {
        MediaMetadata mediaMetadata;
        if (this.mContentView == null || (mediaMetadata = this.mMediaMetadata) == null) {
            return;
        }
        String string = mediaMetadata.getString("android.media.metadata.TITLE");
        this.mMediaTitle = string;
        this.mContentView.setText(string);
        this.mContentView.setEllipsize(TextUtils.TruncateAt.valueOf("END"));
        this.mContentView.setTextSize(1, 14.0f);
        this.mContentView.setSingleLine(true);
        this.mContentView.setTextColor(this.mMediaTextColor);
    }

    public AodMediaLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public AodMediaLayout(Context context) {
        this(context, null);
    }
}
