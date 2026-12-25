package com.oplus.systemui.media.covermedia;

import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Outline;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.Icon;
import android.media.session.MediaController;
import android.media.session.MediaSession;
import android.os.PowerManager;
import android.text.format.DateFormat;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.android.launcher3.icons.FastBitmapDrawable;
import com.android.settingslib.Utils;
import com.android.systemui.R;
import com.android.systemui.media.controls.shared.model.MediaAction;
import com.android.systemui.media.controls.shared.model.MediaButton;
import com.android.systemui.media.controls.shared.model.MediaData;
import com.android.systemui.media.controls.shared.model.MediaNotificationAction;
import com.oplus.keyguard.utils.KeyguardUtils;
import com.oplusos.systemui.common.utils.DrawableUtilsKt;
import com.oplusos.systemui.notification.logger.OplusNotificationLogger;
import java.lang.invoke.VarHandle;
import java.util.Arrays;
import java.util.Calendar;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlin.text.StringsKt__StringsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusCoverMediaView extends ConstraintLayout {
    public static final Companion Companion = new Companion();
    private static final String HOUR_FORMAT_12 = "h";
    private static final String HOUR_FORMAT_24 = "H";
    private static final String MINUTE_FORMAT = "mm";
    private static final String SPOTIFY_KEY = "com.spotify.music";
    private static final String TAG = "OplusCoverMediaView";
    private MediaController controller;
    public ImageButton mActionNext;
    public ImageButton mActionPlayPause;
    public ImageButton mActionPrev;
    public ConstraintLayout mActions;
    public ImageView mAlbumView;
    public ImageView mAppIcon;
    public TextView mArtistText;
    private Calendar mCalendar;
    private TextView mClockTimeSymbol;
    private String mHour;
    private String mKey;
    public ImageButton mLike;
    private String mMinutes;
    private PowerManager mPM;
    private TextView mTimeHour;
    private TextView mTimeMinute;
    public TextView mTitleText;
    private MediaSession.Token mToken;
    public int mediaAppIconSize;
    public int mediaPanelAlbumSize;
    public int radiusCorner;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public OplusCoverMediaView(Context context) {
        super(context);
    }

    public static void setSemanticButton$default(OplusCoverMediaView oplusCoverMediaView, ImageButton imageButton, MediaAction mediaAction) {
        if (mediaAction == null) {
            imageButton.setImageIcon(null);
            imageButton.setContentDescription(null);
            imageButton.setEnabled(false);
            imageButton.setVisibility(8);
            return;
        }
        imageButton.setImageIcon(mediaAction.getMediaActionEx().getIcon());
        imageButton.setContentDescription(mediaAction.getContentDescription());
        Runnable action = mediaAction.getAction();
        if (action == null || !mediaAction.getMediaActionEx().getEnabled()) {
            imageButton.setEnabled(false);
        } else {
            imageButton.setEnabled(true);
            OplusCoverMediaView$setSemanticButton$1 oplusCoverMediaView$setSemanticButton$1 = new OplusCoverMediaView$setSemanticButton$1();
            oplusCoverMediaView$setSemanticButton$1.$action = action;
            oplusCoverMediaView$setSemanticButton$1.this$0 = oplusCoverMediaView;
            VarHandle.storeStoreFence();
            imageButton.setOnClickListener(oplusCoverMediaView$setSemanticButton$1);
        }
        imageButton.setVisibility(0);
    }

    public final void bindPlayer(MediaData mediaData, String str) {
        int iIntValue;
        OplusNotificationLogger.logCoverMediaPanel(TAG, "bindPlayer() called with: data = " + mediaData + ", key = " + str);
        this.mKey = str;
        MediaSession.Token token = mediaData.getToken();
        MediaSession.Token token2 = this.mToken;
        if (token2 == null || !token2.equals(token)) {
            this.mToken = token;
        }
        MediaSession.Token token3 = this.mToken;
        this.controller = token3 != null ? new MediaController(getContext(), token3) : null;
        if (mediaData.getSong() != null) {
            CharSequence song = mediaData.getSong();
            TextView textView = this.mTitleText;
            if (textView == null) {
                textView = null;
            }
            if (!Intrinsics.areEqual(song, textView.getTag(R.id.cover_header_title))) {
                TextView textView2 = this.mTitleText;
                if (textView2 == null) {
                    textView2 = null;
                }
                textView2.setText(mediaData.getSong());
                TextView textView3 = this.mTitleText;
                if (textView3 == null) {
                    textView3 = null;
                }
                textView3.setTag(R.id.cover_header_title, mediaData.getSong());
            }
        }
        if (mediaData.getArtist() != null) {
            CharSequence artist = mediaData.getArtist();
            TextView textView4 = this.mArtistText;
            if (textView4 == null) {
                textView4 = null;
            }
            if (!Intrinsics.areEqual(artist, textView4.getTag(R.id.cover_header_artist))) {
                TextView textView5 = this.mArtistText;
                if (textView5 == null) {
                    textView5 = null;
                }
                textView5.setText(mediaData.getArtist());
                TextView textView6 = this.mArtistText;
                if (textView6 == null) {
                    textView6 = null;
                }
                textView6.setTag(R.id.cover_header_artist, mediaData.getArtist());
            }
        }
        int i = 0;
        if (mediaData.getArtwork() != null) {
            Icon artwork = mediaData.getArtwork();
            artwork.getClass();
            Drawable drawableLoadDrawable = artwork.loadDrawable(getContext());
            int i2 = this.mediaPanelAlbumSize;
            if (drawableLoadDrawable == null) {
                drawableLoadDrawable = null;
            } else {
                Rect rect = new Rect(0, 0, i2, i2);
                if (rect.width() > i2 || rect.height() > i2) {
                    rect.offset((int) (-((rect.width() - i2) / 2.0f)), (int) (-((rect.height() - i2) / 2.0f)));
                }
                drawableLoadDrawable.setBounds(rect);
            }
            ImageView imageView = this.mAlbumView;
            if (imageView == null) {
                imageView = null;
            }
            imageView.setPadding(0, 0, 0, 0);
            ImageView imageView2 = this.mAlbumView;
            if (imageView2 == null) {
                imageView2 = null;
            }
            imageView2.setImageDrawable(drawableLoadDrawable);
            ImageView imageView3 = this.mAlbumView;
            if (imageView3 == null) {
                imageView3 = null;
            }
            imageView3.setOutlineProvider(new ViewOutlineProvider() { // from class: com.oplus.systemui.media.covermedia.OplusCoverMediaView$bindAlbumToPlayerView$1
                @Override // android.view.ViewOutlineProvider
                public final void getOutline(View view, Outline outline) {
                    if (view != null) {
                        OplusCoverMediaView oplusCoverMediaView = this.this$0;
                        if (outline != null) {
                            outline.setRoundRect(0, 0, view.getWidth(), view.getHeight(), oplusCoverMediaView.radiusCorner);
                        }
                    }
                }
            });
            ImageView imageView4 = this.mAlbumView;
            if (imageView4 == null) {
                imageView4 = null;
            }
            imageView4.setClipToOutline(true);
        } else {
            OplusNotificationLogger.logCoverMediaPanel(TAG, "Media data do not has album!!!");
        }
        str.getClass();
        boolean zContains = StringsKt__StringsKt.contains((CharSequence) str, (CharSequence) "com.spotify.music", false);
        ImageView imageView5 = this.mAppIcon;
        if (imageView5 == null) {
            imageView5 = null;
        }
        imageView5.clearColorFilter();
        if (zContains) {
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inScaled = false;
            Bitmap bitmapDecodeResource = BitmapFactory.decodeResource(getContext().getResources(), R.drawable.spotify_green_icon, options);
            int i3 = this.mediaAppIconSize;
            Bitmap scaleDrawable = DrawableUtilsKt.getScaleDrawable(bitmapDecodeResource, i3, i3);
            ImageView imageView6 = this.mAppIcon;
            if (imageView6 == null) {
                imageView6 = null;
            }
            imageView6.setImageBitmap(scaleDrawable);
        } else {
            try {
                FastBitmapDrawable badgedIcon = Utils.getBadgedIcon(getContext(), getContext().getPackageManager().getApplicationInfoAsUser(mediaData.getPackageName(), 128, mediaData.getUserId()));
                int i4 = this.mediaAppIconSize;
                Drawable roundRectDrawable = DrawableUtilsKt.getRoundRectDrawable(badgedIcon, 0, i4, i4, getContext());
                ImageView imageView7 = this.mAppIcon;
                if (roundRectDrawable != null) {
                    if (imageView7 == null) {
                        imageView7 = null;
                    }
                    imageView7.setImageDrawable(roundRectDrawable);
                } else {
                    if (imageView7 == null) {
                        imageView7 = null;
                    }
                    imageView7.setImageTintList(ColorStateList.valueOf(getContext().getColor(R.color.aod_media_text_primary)));
                    ImageView imageView8 = this.mAppIcon;
                    if (imageView8 == null) {
                        imageView8 = null;
                    }
                    imageView8.setImageResource(R.drawable.ic_music_note);
                }
            } catch (PackageManager.NameNotFoundException unused) {
                OplusNotificationLogger.logCoverMediaPanel(TAG, "Package name not found package=" + mediaData.getPackageName() + " user=" + mediaData.getUserId());
                ImageView imageView9 = this.mAppIcon;
                if (imageView9 == null) {
                    imageView9 = null;
                }
                imageView9.setImageTintList(ColorStateList.valueOf(getContext().getColor(R.color.aod_media_text_primary)));
                ImageView imageView10 = this.mAppIcon;
                if (imageView10 == null) {
                    imageView10 = null;
                }
                imageView10.setImageResource(R.drawable.ic_music_note);
            }
        }
        MediaButton semanticActions = mediaData.getSemanticActions();
        List<MediaNotificationAction> actions = mediaData.getActions();
        if (semanticActions != null) {
            ConstraintLayout constraintLayout = this.mActions;
            if (constraintLayout == null) {
                constraintLayout = null;
            }
            ConstraintLayout.LayoutParams layoutParams = (ConstraintLayout.LayoutParams) constraintLayout.getLayoutParams();
            MediaAction custom0 = semanticActions.getCustom0();
            Context context = ((ViewGroup) this).mContext;
            int iRoundToInt = custom0 == null ? MathKt.roundToInt(context.getResources().getDimension(R.dimen.cover_media_prev_button_margin_left_three)) : MathKt.roundToInt(context.getResources().getDimension(R.dimen.cover_media_prev_button_margin_left_four));
            layoutParams.setMarginStart(iRoundToInt);
            layoutParams.setMarginEnd(iRoundToInt);
            ConstraintLayout constraintLayout2 = this.mActions;
            if (constraintLayout2 == null) {
                constraintLayout2 = null;
            }
            constraintLayout2.setLayoutParams(layoutParams);
            ImageButton imageButton = this.mActionPlayPause;
            if (imageButton == null) {
                imageButton = null;
            }
            setSemanticButton$default(this, imageButton, semanticActions.getPlayOrPause());
            ImageButton imageButton2 = this.mActionNext;
            if (imageButton2 == null) {
                imageButton2 = null;
            }
            setSemanticButton$default(this, imageButton2, semanticActions.getNextOrCustom());
            ImageButton imageButton3 = this.mActionPrev;
            if (imageButton3 == null) {
                imageButton3 = null;
            }
            setSemanticButton$default(this, imageButton3, semanticActions.getPrevOrCustom());
            ImageButton imageButton4 = this.mLike;
            setSemanticButton$default(this, imageButton4 != null ? imageButton4 : null, semanticActions.getCustom0());
            return;
        }
        if (actions.isEmpty()) {
            return;
        }
        List<Integer> actionsToShowInCompact = mediaData.getActionsToShowInCompact();
        ImageButton[] imageButtonArr = new ImageButton[4];
        ImageButton imageButton5 = this.mActionPrev;
        if (imageButton5 == null) {
            imageButton5 = null;
        }
        imageButtonArr[0] = imageButton5;
        ImageButton imageButton6 = this.mActionPlayPause;
        if (imageButton6 == null) {
            imageButton6 = null;
        }
        imageButtonArr[1] = imageButton6;
        ImageButton imageButton7 = this.mActionNext;
        if (imageButton7 == null) {
            imageButton7 = null;
        }
        imageButtonArr[2] = imageButton7;
        ImageButton imageButton8 = this.mLike;
        if (imageButton8 == null) {
            imageButton8 = null;
        }
        imageButtonArr[3] = imageButton8;
        int size = actions.size();
        if (actionsToShowInCompact.isEmpty()) {
            while (i < 4) {
                if (i >= size) {
                    setSemanticButton$default(this, imageButtonArr[i], null);
                }
                i++;
            }
            return;
        }
        int size2 = actionsToShowInCompact.size();
        while (i < 4) {
            if (i >= size2 || (iIntValue = actionsToShowInCompact.get(i).intValue()) < 0 || iIntValue >= size) {
                setSemanticButton$default(this, imageButtonArr[i], null);
            }
            i++;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        Calendar calendar = Calendar.getInstance();
        this.mCalendar = calendar;
        if (calendar != null) {
            calendar.setTimeInMillis(System.currentTimeMillis());
        }
        updateStandardTime$1();
        TextView textView = this.mClockTimeSymbol;
        if (textView != null) {
            textView.setText(KeyguardUtils.Companion.getKeyguardUtils(getContext()).getClockColonSymbol());
        }
    }

    @Override // android.view.View
    public final void onFinishInflate() throws Resources.NotFoundException {
        super.onFinishInflate();
        this.radiusCorner = getContext().getResources().getDimensionPixelSize(R.dimen.aod_custom_action_drawable_corner);
        this.mediaPanelAlbumSize = getContext().getResources().getDimensionPixelSize(R.dimen.aod_media_album_art_size_collapse);
        getContext().getResources().getDimensionPixelSize(R.dimen.aod_custom_action_drawable_size);
        getContext().getResources().getDimensionPixelSize(R.dimen.aod_media_panel_group_padding_horizontal);
        this.mediaAppIconSize = getContext().getResources().getDimensionPixelSize(R.dimen.aod_media_app_icon_size);
        getContext().getResources().getDimensionPixelSize(R.dimen.aod_media_panel_group_padding_vertical);
        this.mAlbumView = (ImageView) requireViewById(R.id.cover_album_art);
        this.mAppIcon = (ImageView) requireViewById(R.id.cover_icon);
        this.mTitleText = (TextView) requireViewById(R.id.cover_header_title);
        this.mArtistText = (TextView) requireViewById(R.id.cover_header_artist);
        this.mActions = (ConstraintLayout) requireViewById(R.id.cover_actions);
        this.mActionPlayPause = (ImageButton) requireViewById(R.id.cover_actionPlayPause);
        this.mActionNext = (ImageButton) requireViewById(R.id.cover_actionNext);
        this.mActionPrev = (ImageButton) requireViewById(R.id.cover_actionPrev);
        this.mLike = (ImageButton) requireViewById(R.id.cover_like);
        this.mTimeHour = (TextView) requireViewById(R.id.clock_time_hour_txt);
        this.mTimeMinute = (TextView) requireViewById(R.id.clock_time_minutes_txt);
        this.mClockTimeSymbol = (TextView) requireViewById(R.id.clock_time_symbol);
        TextView textView = this.mTitleText;
        if (textView == null) {
            textView = null;
        }
        textView.setSelected(true);
        TextView textView2 = this.mArtistText;
        (textView2 != null ? textView2 : null).setSelected(true);
        this.mCalendar = Calendar.getInstance();
        this.mPM = (PowerManager) getContext().getSystemService(PowerManager.class);
    }

    public final void updateStandardTime$1() {
        Integer numValueOf;
        Calendar calendar = this.mCalendar;
        if (calendar == null) {
            return;
        }
        if (calendar != null) {
            calendar.setTimeInMillis(System.currentTimeMillis());
        }
        this.mMinutes = (String) DateFormat.format(MINUTE_FORMAT, this.mCalendar);
        boolean zIs24HourFormat = DateFormat.is24HourFormat(getContext(), -2);
        Calendar calendar2 = this.mCalendar;
        String str = zIs24HourFormat ? (String) DateFormat.format(HOUR_FORMAT_24, calendar2) : (String) DateFormat.format(HOUR_FORMAT_12, calendar2);
        this.mHour = str;
        if (str != null) {
            try {
                numValueOf = Integer.valueOf(Integer.parseInt(str));
            } catch (NumberFormatException unused) {
                OplusNotificationLogger.logCoverMediaPanel(TAG, "fail to parse, mMinutes:" + this.mMinutes + ",mHour:" + this.mHour);
            }
        } else {
            numValueOf = null;
        }
        this.mHour = String.format("%02d", Arrays.copyOf(new Object[]{numValueOf}, 1));
        TextView textView = this.mTimeHour;
        if (textView != null) {
            textView.setText(this.mHour);
        }
        TextView textView2 = this.mTimeMinute;
        if (textView2 != null) {
            textView2.setText(this.mMinutes);
        }
        OplusNotificationLogger.logCoverMediaPanel(TAG, "updateStandardTime mTimeHour:" + this.mHour + ", mTimeMinute:" + this.mMinutes);
    }

    public OplusCoverMediaView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public OplusCoverMediaView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }
}
