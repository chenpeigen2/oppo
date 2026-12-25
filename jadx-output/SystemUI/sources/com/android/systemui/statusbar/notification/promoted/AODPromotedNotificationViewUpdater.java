package com.android.systemui.statusbar.notification.promoted;

import android.R;
import android.app.Notification;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.graphics.drawable.AdaptiveIconDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.util.Log;
import android.util.Size;
import android.view.NotificationHeaderView;
import android.view.NotificationTopLineView;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.Chronometer;
import android.widget.DateTimeView;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.OplusNotificationDateTimeView;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.android.internal.widget.CachingIconView;
import com.android.internal.widget.ImageFloatingTextView;
import com.android.internal.widget.NotificationExpandButton;
import com.android.internal.widget.NotificationMetricTextView;
import com.android.internal.widget.NotificationProgressBar;
import com.android.internal.widget.NotificationProgressDrawable;
import com.android.internal.widget.NotificationProgressModel;
import com.android.systemui.controls.management.StructureAdapter$StructureHolder$$ExternalSyntheticOutline0;
import com.android.systemui.statusbar.notification.promoted.shared.model.PromotedNotificationContentModel;
import com.android.systemui.statusbar.notification.row.shared.ImageModel;
import com.android.systemui.statusbar.notification.row.shared.ImageModelKt;
import com.android.systemui.statusbar.notification.shared.Metric;
import com.android.systemui.util.DimensionKt;
import java.time.Instant;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class AODPromotedNotificationViewUpdater {
    public static final Companion Companion = new Companion();
    private final FrameLayout actionsContainer;
    private final ImageView alertedIcon;
    private final TextView altSubtext;
    private final TextView altTitle;
    private final View alternateExpandTarget;
    private final TextView appNameText;
    private final TextView appNameTextDivider;
    private final ImageFloatingTextView bigText;
    private Chronometer chronometer;
    private ViewStub chronometerStub;
    private final View closeButton;
    private final CachingIconView conversationIcon;
    private final View conversationIconBadge;
    private final TextView conversationText;
    public final int defaultLargeIconSizePx;
    public final Typeface defaultTypeface;
    private final NotificationExpandButton expandButton;
    private final NotificationHeaderView header;
    private final TextView headerText;
    private final TextView headerTextDivider;
    private final TextView headerTextSecondary;
    private final TextView headerTextSecondaryDivider;
    private final CachingIconView icon;
    public final int iconPaddingPx;
    private final ImageView leftIcon;
    private final View mainColumn;
    public final int marginPx;
    public final Typeface metricValueTypeface;
    private final List<MetricView> metricViews;
    private final NotificationProgressBar newProgressBar;
    private final CachingIconView notificationProgressEndIcon;
    private final CachingIconView notificationProgressStartIcon;
    private ProgressBar oldProgressBar;
    private ViewStub oldProgressBarStub;
    private final ImageView profileBadge;
    public final float progressStyleProgressAheadThickness;
    public final float progressStyleProgressThickness;
    private final ImageView rightIcon;
    private final Drawable smallIconBackgroundDrawable;
    private SmallIconSavedState smallIconSavedState;
    private final ImageFloatingTextView text;
    private final TextView time;
    private final TextView timeDivider;
    private final TextView title;
    private final NotificationTopLineView topLine;
    private final TextView verificationDivider;
    private final ImageView verificationIcon;
    private final TextView verificationText;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class SmallIconSavedState {
        private final Drawable background;
        private final Rect padding;

        public SmallIconSavedState(Drawable drawable, Rect rect) {
            this.background = drawable;
            this.padding = rect;
        }

        public final Drawable component1() {
            return this.background;
        }

        public final Rect component2() {
            return this.padding;
        }

        public final SmallIconSavedState copy(Drawable drawable, Rect rect) {
            return new SmallIconSavedState(drawable, rect);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof SmallIconSavedState)) {
                return false;
            }
            SmallIconSavedState smallIconSavedState = (SmallIconSavedState) obj;
            return Intrinsics.areEqual(this.background, smallIconSavedState.background) && Intrinsics.areEqual(this.padding, smallIconSavedState.padding);
        }

        public final Drawable getBackground() {
            return this.background;
        }

        public final Rect getPadding() {
            return this.padding;
        }

        public final int hashCode() {
            Drawable drawable = this.background;
            return this.padding.hashCode() + ((drawable == null ? 0 : drawable.hashCode()) * 31);
        }

        public String toString() {
            return "SmallIconSavedState(background=" + this.background + ", padding=" + this.padding + ")";
        }
    }

    public AODPromotedNotificationViewUpdater(View view) {
        Drawable drawable;
        Drawable drawableMutate;
        ImageView imageView = (ImageView) view.findViewById(R.id.autofill_save_title);
        this.alertedIcon = imageView;
        View viewFindViewById = view.findViewById(R.id.bevel);
        this.alternateExpandTarget = viewFindViewById;
        this.appNameText = (TextView) view.findViewById(R.id.centerInside);
        this.bigText = view.findViewById(R.id.content_preview_image_2_large);
        View viewFindViewById2 = view.findViewById(R.id.divider);
        this.closeButton = viewFindViewById2;
        View viewFindViewById3 = view.findViewById(R.id.fill_parent);
        this.conversationIconBadge = viewFindViewById3;
        this.conversationIcon = view.findViewById(R.id.fill_horizontal);
        this.conversationText = (TextView) view.findViewById(R.id.title);
        NotificationExpandButton notificationExpandButtonFindViewById = view.findViewById(R.id.handwriting);
        this.expandButton = notificationExpandButtonFindViewById;
        this.headerText = (TextView) view.findViewById(R.id.keyguard);
        TextView textView = (TextView) view.findViewById(R.id.keyguard_click_area);
        this.headerTextDivider = textView;
        this.headerTextSecondary = (TextView) view.findViewById(R.id.keyguard_message_area);
        TextView textView2 = (TextView) view.findViewById(R.id.knownSigner);
        this.headerTextSecondaryDivider = textView2;
        this.icon = view.findViewById(R.id.icon);
        ImageView imageView2 = (ImageView) view.findViewById(R.id.new_app_description);
        this.leftIcon = imageView2;
        this.mainColumn = view.findViewById(R.id.qwerty);
        CachingIconView cachingIconViewFindViewById = view.findViewById(R.id.reask_hint);
        this.notificationProgressEndIcon = cachingIconViewFindViewById;
        CachingIconView cachingIconViewFindViewById2 = view.findViewById(R.id.recents);
        this.notificationProgressStartIcon = cachingIconViewFindViewById2;
        this.profileBadge = (ImageView) view.findViewById(R.id.setup);
        this.rightIcon = (ImageView) view.findViewById(R.id.stateHidden);
        this.text = view.findViewById(R.id.vertical_double_arrow);
        this.time = (TextView) view.findViewById(R.id.zoomControls);
        TextView textView3 = (TextView) view.findViewById(R.id.zoom_fit_page);
        this.timeDivider = textView3;
        this.title = (TextView) view.findViewById(R.id.title);
        TextView textView4 = (TextView) view.findViewById(R.id.behind);
        this.altTitle = textView4;
        this.altSubtext = (TextView) view.findViewById(R.id.beginning);
        TextView textView5 = (TextView) view.findViewById(R.id.center_horizontal);
        this.appNameTextDivider = textView5;
        this.header = view.findViewById(R.id.progress_percent);
        this.topLine = view.findViewById(R.id.reconfigurable);
        this.actionsContainer = (FrameLayout) view.findViewById(R.id.autofill_button_bar_spacer);
        TextView textView6 = (TextView) view.findViewById(16909864);
        this.verificationDivider = textView6;
        this.verificationIcon = (ImageView) view.findViewById(16909865);
        this.verificationText = (TextView) view.findViewById(16909866);
        View viewFindViewById4 = view.findViewById(R.id.progress);
        this.oldProgressBarStub = viewFindViewById4 instanceof ViewStub ? (ViewStub) viewFindViewById4 : null;
        NotificationProgressBar notificationProgressBarFindViewById = view.findViewById(R.id.progress);
        this.newProgressBar = notificationProgressBarFindViewById instanceof NotificationProgressBar ? notificationProgressBarFindViewById : null;
        List<MetricView> listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new MetricView[]{new MetricView(view.findViewById(R.id.overlay_display_window_texture), (TextView) view.findViewById(R.id.original_app_icon), view.findViewById(R.id.oval), (Chronometer) view.findViewById(R.id.option1)), new MetricView(view.findViewById(R.id.overlay_display_window_title), (TextView) view.findViewById(R.id.original_message), view.findViewById(R.id.overflow), (Chronometer) view.findViewById(R.id.option2)), new MetricView(view.findViewById(R.id.package_icon), (TextView) view.findViewById(R.id.outsideInset), view.findViewById(R.id.overflow_menu_presenter), (Chronometer) view.findViewById(R.id.option3))});
        this.metricViews = listListOf;
        this.defaultLargeIconSizePx = StructureAdapter$StructureHolder$$ExternalSyntheticOutline0.m(R.dimen.system_gestures_start_threshold, view);
        this.defaultTypeface = Typeface.create("variable-body-medium", 0);
        this.metricValueTypeface = Typeface.create("variable-display-small-emphasized-light", 0);
        this.marginPx = StructureAdapter$StructureHolder$$ExternalSyntheticOutline0.m(R.dimen.preference_screen_header_padding_side_material, view);
        this.iconPaddingPx = StructureAdapter$StructureHolder$$ExternalSyntheticOutline0.m(R.dimen.preference_item_padding_side, view);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(0);
        gradientDrawable.setShape(1);
        int iCeil = (int) Math.ceil(DimensionKt.dpToPx(Double.valueOf(0.5d), view.getContext()));
        gradientDrawable.setStroke(iCeil >= 1 ? iCeil : 1, Color.argb(81, 255, 255, 255));
        this.smallIconBackgroundDrawable = gradientDrawable;
        this.progressStyleProgressThickness = view.getContext().getResources().getDimension(com.android.systemui.R.dimen.notification_aod_progress_style_progress_thickness);
        this.progressStyleProgressAheadThickness = view.getContext().getResources().getDimension(com.android.systemui.R.dimen.notification_aod_progress_style_ahead_progress_thickness);
        View viewFindViewById5 = view.findViewById(R.id.density);
        if (viewFindViewById5 instanceof ViewStub) {
            this.chronometerStub = (ViewStub) viewFindViewById5;
        } else if (viewFindViewById5 instanceof Chronometer) {
            this.chronometer = (Chronometer) viewFindViewById5;
        }
        if (viewFindViewById != null) {
            viewFindViewById.setVisibility(8);
        }
        if (viewFindViewById2 != null) {
            viewFindViewById2.setVisibility(8);
        }
        if (viewFindViewById3 != null) {
            viewFindViewById3.setVisibility(8);
        }
        if (notificationExpandButtonFindViewById != null) {
            notificationExpandButtonFindViewById.setVisibility(8);
        }
        if (imageView2 != null) {
            imageView2.setVisibility(8);
        }
        if (cachingIconViewFindViewById != null) {
            cachingIconViewFindViewById.setVisibility(8);
        }
        if (cachingIconViewFindViewById2 != null) {
            cachingIconViewFindViewById2.setVisibility(8);
        }
        if (imageView != null && (drawable = imageView.getDrawable()) != null && (drawableMutate = drawable.mutate()) != null) {
            drawableMutate.setColorFilter(AodPromotedNotificationColor.SecondaryText.getColorInt(), PorterDuff.Mode.SRC_IN);
        }
        AodPromotedNotificationColor aodPromotedNotificationColor = AodPromotedNotificationColor.SecondaryText;
        setTextViewColor(textView, aodPromotedNotificationColor);
        setTextViewColor(textView2, aodPromotedNotificationColor);
        setTextViewColor(textView3, aodPromotedNotificationColor);
        setTextViewColor(textView6, aodPromotedNotificationColor);
        setTextViewColor(textView4, aodPromotedNotificationColor);
        setTextViewColor(textView5, aodPromotedNotificationColor);
        for (MetricView metricView : listListOf) {
            TextView label = metricView.getLabel();
            if (label != null) {
                setTextViewColor(label, AodPromotedNotificationColor.SecondaryText);
            }
            Chronometer chronometer = metricView.getChronometer();
            if (chronometer != null) {
                setTextViewColor(chronometer, AodPromotedNotificationColor.SecondaryText);
            }
            NotificationMetricTextView textValue = metricView.getTextValue();
            if (textValue != null) {
                setTextViewColor(textValue, AodPromotedNotificationColor.SecondaryText);
            }
        }
        adjustTextViewFont(this.appNameText);
        adjustTextViewFont(this.bigText);
        adjustTextViewFont(this.conversationText);
        adjustTextViewFont(this.headerText);
        adjustTextViewFont(this.headerTextDivider);
        adjustTextViewFont(this.headerTextSecondary);
        adjustTextViewFont(this.headerTextSecondaryDivider);
        adjustTextViewFont(this.text);
        adjustTextViewFont(this.title);
        adjustTextViewFont(this.verificationDivider);
        adjustTextViewFont(this.verificationText);
        adjustTextViewFont(this.time);
        adjustTextViewFont(this.timeDivider);
        adjustTextViewFont(this.altTitle);
        adjustTextViewFont(this.appNameTextDivider);
        for (MetricView metricView2 : this.metricViews) {
            TextView label2 = metricView2.getLabel();
            if (label2 != null) {
                adjustTextViewFont(label2);
            }
            NotificationMetricTextView textValue2 = metricView2.getTextValue();
            if (textValue2 != null) {
                textValue2.setTypeface(this.metricValueTypeface, 0);
            }
            Chronometer chronometer2 = metricView2.getChronometer();
            if (chronometer2 != null) {
                chronometer2.setTypeface(this.metricValueTypeface, 0);
            }
        }
        View view2 = this.mainColumn;
        Object layoutParams = view2 != null ? view2.getLayoutParams() : null;
        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
        if (marginLayoutParams != null) {
            marginLayoutParams.topMargin = Notification.Builder.getContentMarginTop(view.getContext(), R.dimen.picker_top_margin);
        }
    }

    public static boolean getCanShowTime(PromotedNotificationContentModel promotedNotificationContentModel) {
        if (promotedNotificationContentModel.getStyle() == PromotedNotificationContentModel.Style.Call || promotedNotificationContentModel.getStyle() == PromotedNotificationContentModel.Style.CollapsedCall) {
            return true;
        }
        if (promotedNotificationContentModel.getTime() instanceof PromotedNotificationContentModel.When.Time) {
            return Instant.ofEpochMilli(((PromotedNotificationContentModel.When.Time) promotedNotificationContentModel.getTime()).getCurrentTimeMillis()).isAfter(Instant.now());
        }
        return false;
    }

    public static void setTextViewColor(TextView textView, AodPromotedNotificationColor aodPromotedNotificationColor) {
        if (textView != null) {
            textView.setTextColor(aodPromotedNotificationColor.getColorInt());
        }
    }

    public static boolean updateAppName$default(AODPromotedNotificationViewUpdater aODPromotedNotificationViewUpdater, PromotedNotificationContentModel promotedNotificationContentModel, boolean z, boolean z2, int i) {
        if ((i & 2) != 0) {
            z = false;
        }
        if ((i & 4) != 0) {
            z2 = false;
        }
        boolean z3 = z || (z2 && !promotedNotificationContentModel.getPreferSmallIcon());
        CharSequence appName = promotedNotificationContentModel.getAppName();
        if (appName == null || z3) {
            appName = null;
        }
        updateTextView$default(aODPromotedNotificationViewUpdater.appNameText, appName);
        return !(appName == null || appName.length() == 0);
    }

    public static void updateImageView(ImageView imageView, Drawable drawable) {
        Drawable monochrome;
        if (imageView == null) {
            return;
        }
        AdaptiveIconDrawable adaptiveIconDrawable = drawable instanceof AdaptiveIconDrawable ? (AdaptiveIconDrawable) drawable : null;
        if (adaptiveIconDrawable == null || (monochrome = adaptiveIconDrawable.getMonochrome()) == null) {
            monochrome = drawable;
        }
        imageView.setImageDrawable(monochrome);
        imageView.setVisibility(drawable != null ? 0 : 8);
    }

    public static void updateText(ImageFloatingTextView imageFloatingTextView, PromotedNotificationContentModel promotedNotificationContentModel) {
        int i = 1;
        if (imageFloatingTextView != null) {
            imageFloatingTextView.setHasImage(!ImageModelKt.isNullOrEmpty(promotedNotificationContentModel.getSkeletonLargeIcon()));
        }
        CharSequence subText = promotedNotificationContentModel.getSubText();
        if (subText != null && !StringsKt__StringsKt.isBlank(subText)) {
            i = 0;
        }
        if (imageFloatingTextView != null) {
            imageFloatingTextView.setNumIndentLines(i);
        }
        updateTextView$default(imageFloatingTextView, promotedNotificationContentModel.getText());
    }

    public static void updateTextView(TextView textView, CharSequence charSequence, AodPromotedNotificationColor aodPromotedNotificationColor) {
        String string;
        if (textView == null) {
            return;
        }
        setTextViewColor(textView, aodPromotedNotificationColor);
        if (charSequence == null || (string = charSequence.toString()) == null) {
            string = "";
        }
        textView.setText(string);
        textView.setVisibility((charSequence == null || charSequence.length() == 0) ? 8 : 0);
    }

    public static /* synthetic */ void updateTextView$default(TextView textView, CharSequence charSequence) {
        updateTextView(textView, charSequence, AodPromotedNotificationColor.SecondaryText);
    }

    public final void adjustTextViewFont(TextView textView) {
        if (textView != null) {
            textView.setTypeface(this.defaultTypeface, 0);
        }
    }

    public final void inflateChronometer() {
        if (this.chronometer != null) {
            return;
        }
        ViewStub viewStub = this.chronometerStub;
        Chronometer chronometer = (Chronometer) (viewStub != null ? viewStub.inflate() : null);
        this.chronometer = chronometer;
        this.chronometerStub = null;
        if (chronometer != null) {
            String fontFeatureSettings = chronometer.getFontFeatureSettings();
            chronometer.setFontFeatureSettings((fontFeatureSettings != null ? fontFeatureSettings.concat(",") : "").concat("tnum"));
        }
    }

    public final void setMarginEnd(View view, int i) {
        if (view == null) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
        if (marginLayoutParams == null) {
            return;
        }
        marginLayoutParams.setMarginEnd(i);
        view.setLayoutParams(marginLayoutParams);
    }

    public final void update(PromotedNotificationContentModel promotedNotificationContentModel, boolean z, boolean z2) {
        NotificationProgressModel notificationProgressModel;
        switch (promotedNotificationContentModel.getStyle().ordinal()) {
            case 0:
                updateBase(promotedNotificationContentModel, false, this.text);
                break;
            case 1:
                updateBase(promotedNotificationContentModel, true, this.text);
                break;
            case 2:
                updateBase(promotedNotificationContentModel, false, this.bigText);
                break;
            case 3:
                updateCallStyle(promotedNotificationContentModel, false);
                break;
            case 4:
                updateCallStyle(promotedNotificationContentModel, true);
                break;
            case 5:
                updateBase(promotedNotificationContentModel, false, this.text);
                NotificationProgressBar notificationProgressBar = this.newProgressBar;
                if (notificationProgressBar != null) {
                    NotificationProgressDrawable notificationProgressDrawableMutate = notificationProgressBar.getNotificationProgressDrawable().mutate();
                    NotificationProgressDrawable notificationProgressDrawable = notificationProgressDrawableMutate instanceof NotificationProgressDrawable ? notificationProgressDrawableMutate : null;
                    if (notificationProgressDrawable != null) {
                        notificationProgressDrawable.setSegmentHeight(this.progressStyleProgressThickness);
                    }
                    Drawable drawableMutate = notificationProgressBar.getNotificationProgressDrawable().mutate();
                    NotificationProgressDrawable notificationProgressDrawable2 = drawableMutate instanceof NotificationProgressDrawable ? (NotificationProgressDrawable) drawableMutate : null;
                    if (notificationProgressDrawable2 != null) {
                        notificationProgressDrawable2.setFadedSegmentHeight(this.progressStyleProgressAheadThickness);
                    }
                    if (promotedNotificationContentModel.getNewProgress() != null && !promotedNotificationContentModel.getNewProgress().isIndeterminate()) {
                        NotificationProgressModel newProgress = promotedNotificationContentModel.getNewProgress();
                        if (newProgress.isIndeterminate()) {
                            notificationProgressModel = new NotificationProgressModel(AodPromotedNotificationColor.SecondaryText.getColorInt());
                        } else {
                            Notification.ProgressStyle.Segment segment = new Notification.ProgressStyle.Segment(newProgress.getProgressMax());
                            Notification.ProgressStyle.Segment segment2 = new Notification.ProgressStyle.Segment(segment.getLength());
                            segment2.setId(segment.getId());
                            segment2.setColor(AodPromotedNotificationColor.SecondaryText.getColorInt());
                            List listListOf = CollectionsKt__CollectionsJVMKt.listOf(segment2);
                            List<Notification.ProgressStyle.Point> points = newProgress.getPoints();
                            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(points, 10));
                            for (Notification.ProgressStyle.Point point : points) {
                                point.getClass();
                                Notification.ProgressStyle.Point point2 = new Notification.ProgressStyle.Point(point.getPosition());
                                point2.setId(point.getId());
                                point2.setColor(AodPromotedNotificationColor.SecondaryText.getColorInt());
                                arrayList.add(point2);
                            }
                            notificationProgressModel = new NotificationProgressModel(listListOf, CollectionsKt___CollectionsKt.toList(arrayList), newProgress.getProgress(), true, AodPromotedNotificationColor.SecondaryText.getColorInt());
                        }
                        notificationProgressBar.setProgressModel(notificationProgressModel.toBundle());
                        notificationProgressBar.setVisibility(0);
                        break;
                    } else {
                        notificationProgressBar.setVisibility(8);
                        break;
                    }
                }
                break;
            case 6:
            case 7:
                updateBase(promotedNotificationContentModel, false, null);
                for (MetricView metricView : this.metricViews) {
                    View container = metricView.getContainer();
                    if (container != null) {
                        container.setVisibility(8);
                    }
                    TextView label = metricView.getLabel();
                    if (label != null) {
                        label.setVisibility(8);
                    }
                    NotificationMetricTextView textValue = metricView.getTextValue();
                    if (textValue != null) {
                        textValue.setVisibility(8);
                    }
                    Chronometer chronometer = metricView.getChronometer();
                    if (chronometer != null) {
                        chronometer.setVisibility(8);
                    }
                }
                List<Metric> metrics = promotedNotificationContentModel.getMetrics();
                if (metrics != null) {
                    Iterator it = CollectionsKt___CollectionsKt.take(CollectionsKt__CollectionsKt.getIndices(metrics), 3).iterator();
                    while (it.hasNext()) {
                        int iIntValue = ((Number) it.next()).intValue();
                        Metric metric = metrics.get(iIntValue);
                        MetricView metricView2 = this.metricViews.get(iIntValue);
                        View container2 = metricView2.getContainer();
                        if (container2 != null) {
                            container2.setVisibility(0);
                        }
                        TextView label2 = metricView2.getLabel();
                        if (label2 != null) {
                            label2.setVisibility(0);
                        }
                        TextView label3 = metricView2.getLabel();
                        if (label3 != null) {
                            label3.setText(metric.getLabel());
                        }
                        if (metric instanceof Metric.TimeDifference) {
                            Chronometer chronometer2 = metricView2.getChronometer();
                            if (chronometer2 != null) {
                                chronometer2.setVisibility(0);
                            }
                            Chronometer chronometer3 = metricView2.getChronometer();
                            if (chronometer3 != null) {
                                chronometer3.setCountDown(((Metric.TimeDifference) metric).isTimer());
                            }
                            Chronometer chronometer4 = metricView2.getChronometer();
                            if (chronometer4 != null) {
                                chronometer4.setUseAdaptiveFormat(((Metric.TimeDifference) metric).getUseAdaptiveFormat());
                            }
                            Chronometer chronometer5 = metricView2.getChronometer();
                            if (chronometer5 != null) {
                                chronometer5.setFormat(null);
                            }
                            boolean z3 = metric instanceof Metric.TimeDifference.Paused;
                            Chronometer chronometer6 = metricView2.getChronometer();
                            if (chronometer6 != null) {
                                chronometer6.setStarted(!z3);
                            }
                            Chronometer chronometer7 = metricView2.getChronometer();
                            if (chronometer7 != null) {
                                chronometer7.setLowFrequency(!z3 && z2);
                            }
                            Metric.TimeDifference timeDifference = (Metric.TimeDifference) metric;
                            if (timeDifference instanceof Metric.TimeDifference.ElapsedRealtime) {
                                Chronometer chronometer8 = metricView2.getChronometer();
                                if (chronometer8 != null) {
                                    chronometer8.setBase(((Metric.TimeDifference.ElapsedRealtime) metric).getZeroElapsedRealtime());
                                }
                            } else if (timeDifference instanceof Metric.TimeDifference.Instant) {
                                Chronometer chronometer9 = metricView2.getChronometer();
                                if (chronometer9 != null) {
                                    chronometer9.setBase(((Metric.TimeDifference.Instant) metric).getZeroTime());
                                }
                            } else if (!(timeDifference instanceof Metric.TimeDifference.Paused)) {
                                LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                                return;
                            } else {
                                Chronometer chronometer10 = metricView2.getChronometer();
                                if (chronometer10 != null) {
                                    chronometer10.setPausedDuration(((Metric.TimeDifference.Paused) metric).getPausedDuration());
                                }
                            }
                        } else {
                            if (!(metric instanceof Metric.Text)) {
                                LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                                return;
                            }
                            NotificationMetricTextView textValue2 = metricView2.getTextValue();
                            if (textValue2 != null) {
                                textValue2.setVisibility(0);
                            }
                            NotificationMetricTextView textValue3 = metricView2.getTextValue();
                            if (textValue3 != null) {
                                textValue3.setTextVariants(((Metric.Text) metric).getTextVariants());
                            }
                        }
                    }
                    break;
                }
                break;
            case 8:
                break;
            default:
                LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                return;
        }
        Chronometer chronometer11 = this.chronometer;
        if (chronometer11 != null) {
            chronometer11.setLowFrequency(z2);
        }
        ImageView imageView = this.alertedIcon;
        if (imageView != null) {
            imageView.setVisibility(z ? 0 : 8);
        }
    }

    public final void updateBase(PromotedNotificationContentModel promotedNotificationContentModel, boolean z, ImageFloatingTextView imageFloatingTextView) {
        int iMin;
        Size size;
        TextView textView = z ? this.title : this.altTitle;
        TextView textView2 = this.title;
        if (textView2 != null) {
            textView2.setVisibility(textView != this.altTitle ? 0 : 8);
        }
        switch (promotedNotificationContentModel.getStyle().ordinal()) {
            case 0:
            case 1:
            case 2:
                CharSequence subText = promotedNotificationContentModel.getSubText();
                boolean z2 = subText == null || subText.length() == 0;
                CharSequence text = promotedNotificationContentModel.getText();
                boolean z3 = text == null || text.length() == 0;
                boolean z4 = promotedNotificationContentModel.getOldProgress() != null;
                updateTextView(textView, promotedNotificationContentModel.getTitle(), AodPromotedNotificationColor.PrimaryText);
                boolean zUpdateAppName$default = updateAppName$default(this, promotedNotificationContentModel, false, true, 2);
                updateTextView$default(this.altSubtext, promotedNotificationContentModel.getSubText());
                updateTimeAndChronometer(promotedNotificationContentModel);
                updateProfileBadge(promotedNotificationContentModel, false);
                boolean z5 = z2 && z3;
                NotificationHeaderView notificationHeaderView = this.header;
                if (notificationHeaderView != null) {
                    notificationHeaderView.centerTopLine(z5 && !z4);
                }
                FrameLayout frameLayout = this.actionsContainer;
                if (frameLayout != null) {
                    frameLayout.setVisibility(!z5 ? 0 : 8);
                }
                updateHeaderDividers(promotedNotificationContentModel, !zUpdateAppName$default, false);
                break;
            case 3:
            case 4:
                Log.wtf("AODPromotedNotification", "updateHeader called for call style. Style is: " + promotedNotificationContentModel.getStyle());
                break;
            case 5:
                CharSequence subText2 = promotedNotificationContentModel.getSubText();
                boolean z6 = subText2 == null || subText2.length() == 0;
                CharSequence text2 = promotedNotificationContentModel.getText();
                boolean z7 = text2 == null || text2.length() == 0;
                updateTextView(textView, promotedNotificationContentModel.getTitle(), AodPromotedNotificationColor.PrimaryText);
                boolean zUpdateAppName$default2 = updateAppName$default(this, promotedNotificationContentModel, false, true, 2);
                updateTextView$default(this.altSubtext, promotedNotificationContentModel.getSubText());
                updateTimeAndChronometer(promotedNotificationContentModel);
                updateProfileBadge(promotedNotificationContentModel, false);
                boolean z8 = z6 && z7;
                NotificationHeaderView notificationHeaderView2 = this.header;
                if (notificationHeaderView2 != null) {
                    notificationHeaderView2.centerTopLine(z8);
                }
                FrameLayout frameLayout2 = this.actionsContainer;
                if (frameLayout2 != null) {
                    frameLayout2.setVisibility(0);
                }
                updateHeaderDividers(promotedNotificationContentModel, !zUpdateAppName$default2, false);
                break;
            case 6:
            case 7:
                CharSequence title = promotedNotificationContentModel.getTitle();
                boolean z9 = title == null || title.length() == 0;
                updateTextView(textView, promotedNotificationContentModel.getTitle(), AodPromotedNotificationColor.PrimaryText);
                boolean zUpdateAppName$default3 = updateAppName$default(this, promotedNotificationContentModel, false, !z9, 2);
                updateTextView$default(this.headerTextSecondary, promotedNotificationContentModel.getSubText());
                updateTimeAndChronometer(promotedNotificationContentModel);
                updateProfileBadge(promotedNotificationContentModel, false);
                NotificationHeaderView notificationHeaderView3 = this.header;
                if (notificationHeaderView3 != null) {
                    notificationHeaderView3.centerTopLine(false);
                }
                FrameLayout frameLayout3 = this.actionsContainer;
                if (frameLayout3 != null) {
                    frameLayout3.setVisibility(0);
                }
                updateHeaderDividers(promotedNotificationContentModel, true ^ zUpdateAppName$default3, z9);
                break;
            case 8:
                Log.wtf("AODPromotedNotification", "updateHeader called for ineligible style.");
                break;
            default:
                LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                return;
        }
        if (textView == null) {
            updateTextView(this.title, promotedNotificationContentModel.getTitle(), AodPromotedNotificationColor.PrimaryText);
        }
        updateText(imageFloatingTextView, promotedNotificationContentModel);
        updateNotifIcon(this.icon, promotedNotificationContentModel.getSkeletonNotifIcon(), promotedNotificationContentModel.getIconLevel());
        ImageModel skeletonLargeIcon = promotedNotificationContentModel.getSkeletonLargeIcon();
        updateImageView(this.rightIcon, skeletonLargeIcon != null ? skeletonLargeIcon.getDrawable() : null);
        Drawable drawable = skeletonLargeIcon != null ? skeletonLargeIcon.getDrawable() : null;
        if (drawable == null) {
            size = new Size(0, 0);
        } else {
            int intrinsicWidth = drawable.getIntrinsicWidth();
            int intrinsicHeight = drawable.getIntrinsicHeight();
            int i = this.defaultLargeIconSizePx;
            if (intrinsicWidth <= 0 || intrinsicHeight <= 0 || intrinsicWidth <= intrinsicHeight) {
                iMin = i;
            } else {
                float f = i;
                iMin = Math.min((int) ((f * intrinsicWidth) / intrinsicHeight), (int) (1.7777778f * f));
            }
            size = new Size(iMin, i);
        }
        ImageView imageView = this.rightIcon;
        int i2 = this.marginPx;
        if (imageView != null) {
            int width = size.getWidth();
            int height = size.getHeight();
            ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
            if (marginLayoutParams != null) {
                marginLayoutParams.width = width;
                marginLayoutParams.height = height;
                marginLayoutParams.setMarginEnd(i2);
                imageView.setLayoutParams(marginLayoutParams);
            }
        }
        int width2 = (skeletonLargeIcon != null ? skeletonLargeIcon.getDrawable() : null) != null ? (i2 * 2) + size.getWidth() : i2;
        NotificationTopLineView notificationTopLineView = this.topLine;
        if (notificationTopLineView != null) {
            notificationTopLineView.setHeaderTextMarginEnd(width2);
        }
        TextView textView3 = this.altSubtext;
        CharSequence text3 = textView3 != null ? textView3.getText() : null;
        if (text3 == null || StringsKt__StringsKt.isBlank(text3)) {
            ImageFloatingTextView imageFloatingTextView2 = this.bigText;
            if (imageFloatingTextView2 != null) {
                imageFloatingTextView2.setImageEndMargin(width2);
            }
            ImageFloatingTextView imageFloatingTextView3 = this.text;
            if (imageFloatingTextView3 != null) {
                imageFloatingTextView3.setImageEndMargin(width2);
            }
        } else {
            setMarginEnd(this.altSubtext, width2);
            ImageFloatingTextView imageFloatingTextView4 = this.bigText;
            if (imageFloatingTextView4 != null) {
                imageFloatingTextView4.setImageEndMargin(i2);
            }
            ImageFloatingTextView imageFloatingTextView5 = this.text;
            if (imageFloatingTextView5 != null) {
                imageFloatingTextView5.setImageEndMargin(i2);
            }
        }
        if (promotedNotificationContentModel.getStyle() == PromotedNotificationContentModel.Style.Progress || promotedNotificationContentModel.getOldProgress() == null || promotedNotificationContentModel.getOldProgress().getMax() == 0 || promotedNotificationContentModel.getOldProgress().isIndeterminate) {
            ProgressBar progressBar = this.oldProgressBar;
            if (progressBar != null) {
                progressBar.setVisibility(8);
                return;
            }
            return;
        }
        if (this.oldProgressBar == null) {
            ViewStub viewStub = this.oldProgressBarStub;
            this.oldProgressBar = (ProgressBar) (viewStub != null ? viewStub.inflate() : null);
            this.oldProgressBarStub = null;
        }
        ProgressBar progressBar2 = this.oldProgressBar;
        if (progressBar2 == null) {
            return;
        }
        progressBar2.setProgressTintList(ColorStateList.valueOf(AodPromotedNotificationColor.SecondaryText.getColorInt()));
        progressBar2.setProgress(promotedNotificationContentModel.getOldProgress().getProgress());
        progressBar2.setMax(promotedNotificationContentModel.getOldProgress().getMax());
        progressBar2.setIndeterminate(promotedNotificationContentModel.getOldProgress().isIndeterminate);
        progressBar2.setVisibility(0);
    }

    public final void updateCallStyle(PromotedNotificationContentModel promotedNotificationContentModel, boolean z) {
        updateAppName$default(this, promotedNotificationContentModel, z, false, 4);
        updateTimeAndChronometer(promotedNotificationContentModel);
        updateProfileBadge(promotedNotificationContentModel, true);
        ImageView imageView = this.verificationIcon;
        ImageModel verificationIcon = promotedNotificationContentModel.getVerificationIcon();
        updateImageView(imageView, verificationIcon != null ? verificationIcon.getDrawable() : null);
        updateTextView$default(this.verificationText, promotedNotificationContentModel.getVerificationText());
        CharSequence title = promotedNotificationContentModel.getTitle();
        if (title != null) {
            title.length();
        }
        CharSequence appName = promotedNotificationContentModel.getAppName();
        boolean z2 = (appName == null || appName.length() == 0 || z) ? false : true;
        boolean z3 = promotedNotificationContentModel.getTime() != null;
        boolean z4 = (ImageModelKt.isNullOrEmpty(promotedNotificationContentModel.getVerificationIcon()) && promotedNotificationContentModel.getVerificationText() == null) ? false : true;
        boolean z5 = z2 || z3;
        boolean z6 = z2 && z3;
        boolean z7 = z5 && z4;
        TextView textView = this.timeDivider;
        if (textView != null) {
            textView.setVisibility(z6 ? 0 : 8);
        }
        TextView textView2 = this.verificationDivider;
        if (textView2 != null) {
            textView2.setVisibility(z7 ? 0 : 8);
        }
        if (promotedNotificationContentModel.getSkeletonNotifIcon() instanceof PromotedNotificationContentModel.NotifIcon.SmallIcon) {
            CachingIconView cachingIconView = this.conversationIcon;
            if (cachingIconView != null) {
                int i = this.iconPaddingPx;
                cachingIconView.setPadding(i, i, i, i);
            }
            CachingIconView cachingIconView2 = this.conversationIcon;
            if (cachingIconView2 != null) {
                cachingIconView2.setClipToOutline(false);
            }
        }
        updateNotifIcon(this.conversationIcon, promotedNotificationContentModel.getSkeletonNotifIcon(), promotedNotificationContentModel.getIconLevel());
        CachingIconView cachingIconView3 = this.conversationIcon;
        Object layoutParams = cachingIconView3 != null ? cachingIconView3.getLayoutParams() : null;
        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
        if (marginLayoutParams != null) {
            marginLayoutParams.bottomMargin = this.marginPx;
            CachingIconView cachingIconView4 = this.conversationIcon;
            if (cachingIconView4 != null) {
                cachingIconView4.setLayoutParams(marginLayoutParams);
            }
        }
        updateTextView(this.conversationText, promotedNotificationContentModel.getTitle(), AodPromotedNotificationColor.PrimaryText);
        updateText(this.text, promotedNotificationContentModel);
    }

    public final void updateHeaderDividers(PromotedNotificationContentModel promotedNotificationContentModel, boolean z, boolean z2) {
        CharSequence subText;
        List<Metric> metrics = promotedNotificationContentModel.getMetrics();
        boolean z3 = (metrics == null || metrics.isEmpty() || (subText = promotedNotificationContentModel.getSubText()) == null || subText.length() == 0) ? false : true;
        CharSequence appName = promotedNotificationContentModel.getAppName();
        boolean z4 = (appName == null || appName.length() == 0 || z) ? false : true;
        CharSequence title = promotedNotificationContentModel.getTitle();
        boolean z5 = (title == null || title.length() == 0 || z2) ? false : true;
        boolean z6 = (promotedNotificationContentModel.getTime() instanceof PromotedNotificationContentModel.When.Chronometer) || getCanShowTime(promotedNotificationContentModel);
        boolean z7 = z4 || z5;
        boolean z8 = z4 || z3 || z5;
        boolean z9 = z5 && z4;
        boolean z10 = z7 && z3;
        boolean z11 = z8 && z6;
        TextView textView = this.headerTextSecondaryDivider;
        if (textView != null) {
            textView.setVisibility(z10 ? 0 : 8);
        }
        TextView textView2 = this.timeDivider;
        if (textView2 != null) {
            textView2.setVisibility(z11 ? 0 : 8);
        }
        TextView textView3 = this.appNameTextDivider;
        if (textView3 != null) {
            textView3.setVisibility(z9 ? 0 : 8);
        }
    }

    public final void updateNotifIcon(CachingIconView cachingIconView, PromotedNotificationContentModel.NotifIcon notifIcon, int i) {
        if (cachingIconView == null) {
            return;
        }
        if (!(notifIcon instanceof PromotedNotificationContentModel.NotifIcon.SmallIcon)) {
            if (!(notifIcon instanceof PromotedNotificationContentModel.NotifIcon.AppIcon)) {
                cachingIconView.setVisibility(8);
                return;
            }
            if (this.smallIconSavedState == null) {
                this.smallIconSavedState = new SmallIconSavedState(cachingIconView.getBackground(), new Rect(cachingIconView.getPaddingLeft(), cachingIconView.getPaddingTop(), cachingIconView.getPaddingRight(), cachingIconView.getPaddingBottom()));
            }
            cachingIconView.setBackground((Drawable) null);
            cachingIconView.setPadding(0, 0, 0, 0);
            updateImageView(cachingIconView, ((PromotedNotificationContentModel.NotifIcon.AppIcon) notifIcon).getDrawable());
            return;
        }
        SmallIconSavedState smallIconSavedState = this.smallIconSavedState;
        if (smallIconSavedState != null) {
            cachingIconView.setBackground(smallIconSavedState.getBackground());
            Rect padding = smallIconSavedState.getPadding();
            cachingIconView.setPadding(padding.left, padding.top, padding.right, padding.bottom);
            this.smallIconSavedState = null;
        }
        ImageModel imageModel = ((PromotedNotificationContentModel.NotifIcon.SmallIcon) notifIcon).getImageModel();
        updateImageView(cachingIconView, imageModel != null ? imageModel.getDrawable() : null);
        cachingIconView.setImageLevel(i);
        cachingIconView.setBackground(this.smallIconBackgroundDrawable);
        AodPromotedNotificationColor aodPromotedNotificationColor = AodPromotedNotificationColor.PrimaryText;
        cachingIconView.setBackgroundColor(aodPromotedNotificationColor.getColorInt());
        cachingIconView.setOriginalIconColor(aodPromotedNotificationColor.getColorInt());
    }

    public final void updateProfileBadge(PromotedNotificationContentModel promotedNotificationContentModel, boolean z) {
        if ((!promotedNotificationContentModel.getPreferSmallIcon() && !z) || promotedNotificationContentModel.getProfileBadgeBitmap() == null) {
            ImageView imageView = this.profileBadge;
            if (imageView != null) {
                imageView.setVisibility(8);
                return;
            }
            return;
        }
        ImageView imageView2 = this.profileBadge;
        if (imageView2 != null) {
            imageView2.setImageBitmap(promotedNotificationContentModel.getProfileBadgeBitmap());
        }
        ImageView imageView3 = this.profileBadge;
        if (imageView3 != null) {
            imageView3.setVisibility(0);
        }
        ImageView imageView4 = this.profileBadge;
        if (imageView4 != null) {
            imageView4.setColorFilter(AodPromotedNotificationColor.PrimaryText.getColorInt(), PorterDuff.Mode.SRC_IN);
        }
    }

    public final void updateTimeAndChronometer(PromotedNotificationContentModel promotedNotificationContentModel) {
        if (!getCanShowTime(promotedNotificationContentModel)) {
            TextView textView = this.time;
            if (textView != null) {
                textView.setVisibility(8);
            }
            Chronometer chronometer = this.chronometer;
            if (chronometer != null) {
                chronometer.setVisibility(8);
            }
            Chronometer chronometer2 = this.chronometer;
            if (chronometer2 != null) {
                chronometer2.stop();
            }
            if (promotedNotificationContentModel.getTime() instanceof PromotedNotificationContentModel.When.Chronometer) {
                inflateChronometer();
                Chronometer chronometer3 = this.chronometer;
                if (chronometer3 != null) {
                    chronometer3.setBase(((PromotedNotificationContentModel.When.Chronometer) promotedNotificationContentModel.getTime()).getElapsedRealtimeMillis());
                }
                Chronometer chronometer4 = this.chronometer;
                if (chronometer4 != null) {
                    chronometer4.setCountDown(((PromotedNotificationContentModel.When.Chronometer) promotedNotificationContentModel.getTime()).isCountDown);
                }
                Chronometer chronometer5 = this.chronometer;
                if (chronometer5 != null) {
                    chronometer5.setStarted(true);
                }
                Chronometer chronometer6 = this.chronometer;
                if (chronometer6 != null) {
                    chronometer6.setLowFrequency(true);
                }
                Chronometer chronometer7 = this.chronometer;
                if (chronometer7 != null) {
                    chronometer7.setVisibility(0);
                }
                setTextViewColor(this.chronometer, AodPromotedNotificationColor.SecondaryText);
                return;
            }
            return;
        }
        if (promotedNotificationContentModel.getTime() instanceof PromotedNotificationContentModel.When.Time) {
            DateTimeView dateTimeView = this.time;
            if (dateTimeView instanceof DateTimeView) {
                dateTimeView.setTime(((PromotedNotificationContentModel.When.Time) promotedNotificationContentModel.getTime()).getCurrentTimeMillis());
            } else if (dateTimeView instanceof OplusNotificationDateTimeView) {
                ((OplusNotificationDateTimeView) dateTimeView).setTime(((PromotedNotificationContentModel.When.Time) promotedNotificationContentModel.getTime()).getCurrentTimeMillis());
            } else {
                Log.e("AODPromotedNotification", "Unknown time view type");
            }
        }
        if (promotedNotificationContentModel.getTime() instanceof PromotedNotificationContentModel.When.Chronometer) {
            inflateChronometer();
            Chronometer chronometer8 = this.chronometer;
            if (chronometer8 != null) {
                chronometer8.setBase(((PromotedNotificationContentModel.When.Chronometer) promotedNotificationContentModel.getTime()).getElapsedRealtimeMillis());
            }
            Chronometer chronometer9 = this.chronometer;
            if (chronometer9 != null) {
                chronometer9.setCountDown(((PromotedNotificationContentModel.When.Chronometer) promotedNotificationContentModel.getTime()).isCountDown);
            }
            Chronometer chronometer10 = this.chronometer;
            if (chronometer10 != null) {
                chronometer10.setStarted(true);
            }
        } else {
            Chronometer chronometer11 = this.chronometer;
            if (chronometer11 != null) {
                chronometer11.stop();
            }
        }
        TextView textView2 = this.time;
        AodPromotedNotificationColor aodPromotedNotificationColor = AodPromotedNotificationColor.SecondaryText;
        setTextViewColor(textView2, aodPromotedNotificationColor);
        setTextViewColor(this.chronometer, aodPromotedNotificationColor);
        TextView textView3 = this.time;
        if (textView3 != null) {
            textView3.setVisibility(promotedNotificationContentModel.getTime() instanceof PromotedNotificationContentModel.When.Time ? 0 : 8);
        }
        Chronometer chronometer12 = this.chronometer;
        if (chronometer12 != null) {
            chronometer12.setVisibility(promotedNotificationContentModel.getTime() instanceof PromotedNotificationContentModel.When.Chronometer ? 0 : 8);
        }
    }
}
