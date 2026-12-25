package com.google.android.setupdesign.view;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.PorterDuff;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.ViewTreeLifecycleOwner;
import com.android.systemui.R;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.android.material.card.MaterialCardView;
import com.google.android.material.color.MaterialColors;
import com.google.android.material.progressindicator.CircularProgressIndicator;
import com.google.android.material.progressindicator.LinearProgressIndicator;
import com.google.android.setupcompat.restore.restoreprogress.ProgressUiType;
import com.google.android.setupcompat.util.Logger;
import com.google.android.setupdesign.data.SetupProgressUiData;
import com.google.android.setupdesign.data.SetupProgressViewModel;
import java.lang.invoke.VarHandle;
import kotlinx.coroutines.BuildersKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class SetupProgressBottomSheet extends BottomSheetDialog {
    public static final Companion Companion = new Companion();
    public static final String TAG = "SetupProgressBottomSheet";
    private static final Logger logger = new Logger(TAG);
    private ViewBinding binding;
    private final SetupProgressViewModel viewModel;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class ViewBinding {
        private final MaterialCardView cardContainer;
        private final TextView cardDescriptionView;
        private final ImageView cardIconView;
        private final CircularProgressIndicator cardIndicatorView;
        private final View cardItemSpacer;
        private final TextView cardTitleView;
        private final TextView descriptionView;
        private final Button dismissButton;
        private final ImageView iconView;
        private final LinearProgressIndicator progressBar;
        private final LinearLayout progressBarContainer;
        private final TextView progressPercentageView;
        private final View root;
        private final TextView titleView;

        public ViewBinding(View view) {
            this.root = view;
            this.iconView = (ImageView) view.findViewById(R.id.sud_setup_progress_bottom_sheet_icon);
            this.titleView = (TextView) view.findViewById(R.id.sud_setup_progress_bottom_sheet_title);
            this.descriptionView = (TextView) view.findViewById(R.id.sud_setup_progress_bottom_sheet_description);
            this.progressBarContainer = (LinearLayout) view.findViewById(R.id.sud_setup_progress_bottom_sheet_progress_bar_container);
            this.progressBar = (LinearProgressIndicator) view.findViewById(R.id.sud_setup_progress_bottom_sheet_progress_bar);
            this.progressPercentageView = (TextView) view.findViewById(R.id.sud_setup_progress_bottom_sheet_progress_percentage);
            this.cardContainer = (MaterialCardView) view.findViewById(R.id.sud_setup_progress_bottom_sheet_card_view);
            this.cardIconView = (ImageView) view.findViewById(R.id.sud_setup_progress_bottom_sheet_card_icon);
            this.cardIndicatorView = (CircularProgressIndicator) view.findViewById(R.id.sud_setup_progress_bottom_sheet_card_indicator);
            this.cardTitleView = (TextView) view.findViewById(R.id.sud_setup_progress_bottom_sheet_card_title);
            this.cardDescriptionView = (TextView) view.findViewById(R.id.sud_setup_progress_bottom_sheet_card_description);
            this.cardItemSpacer = view.findViewById(R.id.sud_setup_progress_bottom_sheet_card_item_spacer);
            this.dismissButton = (Button) view.findViewById(R.id.sud_setup_progress_bottom_sheet_dismiss_button);
        }

        public final MaterialCardView getCardContainer() {
            return this.cardContainer;
        }

        public final TextView getCardDescriptionView() {
            return this.cardDescriptionView;
        }

        public final ImageView getCardIconView() {
            return this.cardIconView;
        }

        public final CircularProgressIndicator getCardIndicatorView() {
            return this.cardIndicatorView;
        }

        public final View getCardItemSpacer() {
            return this.cardItemSpacer;
        }

        public final TextView getCardTitleView() {
            return this.cardTitleView;
        }

        public final TextView getDescriptionView() {
            return this.descriptionView;
        }

        public final Button getDismissButton() {
            return this.dismissButton;
        }

        public final ImageView getIconView() {
            return this.iconView;
        }

        public final LinearProgressIndicator getProgressBar() {
            return this.progressBar;
        }

        public final LinearLayout getProgressBarContainer() {
            return this.progressBarContainer;
        }

        public final TextView getProgressPercentageView() {
            return this.progressPercentageView;
        }

        public final View getRoot() {
            return this.root;
        }

        public final TextView getTitleView() {
            return this.titleView;
        }
    }

    public SetupProgressBottomSheet(Context context, SetupProgressViewModel setupProgressViewModel) {
        super(context, R.style.SudThemeOverlay_BottomSheetDialog_Rounded);
        this.viewModel = setupProgressViewModel;
    }

    public static final void access$updateViews(SetupProgressBottomSheet setupProgressBottomSheet, SetupProgressUiData setupProgressUiData) {
        int color;
        ViewBinding viewBinding = setupProgressBottomSheet.binding;
        if (viewBinding != null) {
            if (setupProgressUiData.getProgressUiType() == ProgressUiType.ERROR_SOLID) {
                try {
                    color = MaterialColors.getColor(android.R.attr.colorError, viewBinding.getIconView());
                } catch (Exception e) {
                    logger.e("Failed to get color for attribute: 16844099", e);
                    color = 0;
                }
            } else {
                color = viewBinding.getIconView().getContext().getColor(R.color.sud_color_primary);
            }
            setBitmapAndVisibility(viewBinding.getIconView(), setupProgressUiData.getBottomSheetIcon(), color, true);
            setTextAndVisibility(viewBinding.getTitleView(), setupProgressUiData.getBottomSheetTitle());
            setTextAndVisibility(viewBinding.getDescriptionView(), setupProgressUiData.getBottomSheetDescription());
            boolean bottomSheetProgressBarVisible = setupProgressUiData.getBottomSheetProgressBarVisible();
            int progressValue = setupProgressUiData.getProgressValue();
            ViewBinding viewBinding2 = setupProgressBottomSheet.binding;
            if (viewBinding2 != null) {
                viewBinding2.getProgressBarContainer().setVisibility(bottomSheetProgressBarVisible ? 0 : 8);
                if (bottomSheetProgressBarVisible) {
                    viewBinding2.getProgressBar().setProgress(progressValue);
                    viewBinding2.getProgressPercentageView().setText(setupProgressBottomSheet.getContext().getResources().getString(R.string.sud_setup_progress_percentage, Integer.valueOf(progressValue)));
                }
            }
            boolean bottomSheetCardVisible = setupProgressUiData.getBottomSheetCardVisible();
            boolean bottomSheetCardHighlighted = setupProgressUiData.getBottomSheetCardHighlighted();
            boolean bottomSheetCardShowIndicator = setupProgressUiData.getBottomSheetCardShowIndicator();
            Bitmap bottomSheetCardIcon = setupProgressUiData.getBottomSheetCardIcon();
            String bottomSheetCardTitle = setupProgressUiData.getBottomSheetCardTitle();
            String bottomSheetCardDescription = setupProgressUiData.getBottomSheetCardDescription();
            ViewBinding viewBinding3 = setupProgressBottomSheet.binding;
            if (viewBinding3 != null) {
                viewBinding3.getCardContainer().setVisibility(bottomSheetCardVisible ? 0 : 8);
                viewBinding3.getCardIndicatorView().setVisibility(bottomSheetCardShowIndicator ? 0 : 8);
                setTextAndVisibility(viewBinding3.getCardTitleView(), bottomSheetCardTitle);
                setTextAndVisibility(viewBinding3.getCardDescriptionView(), bottomSheetCardDescription);
                viewBinding3.getCardItemSpacer().setVisibility((bottomSheetCardTitle == null || bottomSheetCardTitle.length() == 0 || bottomSheetCardDescription == null || bottomSheetCardDescription.length() == 0) ? 8 : 0);
                if (bottomSheetCardHighlighted) {
                    viewBinding3.getCardContainer().setCardBackgroundColor(viewBinding3.getCardContainer().getContext().getColor(R.color.sud_color_tertiary_container));
                    viewBinding3.getCardIndicatorView().setIndicatorColor(viewBinding3.getCardIndicatorView().getContext().getColor(R.color.sud_color_on_tertiary));
                    setBitmapAndVisibility(viewBinding3.getCardIconView(), bottomSheetCardIcon, viewBinding3.getCardIconView().getContext().getColor(R.color.sud_color_on_tertiary), !bottomSheetCardShowIndicator);
                    viewBinding3.getCardTitleView().setTextColor(viewBinding3.getCardTitleView().getContext().getColor(R.color.sud_color_on_tertiary_container));
                    viewBinding3.getCardDescriptionView().setTextColor(viewBinding3.getCardDescriptionView().getContext().getColor(R.color.sud_color_on_tertiary_container));
                } else {
                    viewBinding3.getCardContainer().setCardBackgroundColor(viewBinding3.getCardContainer().getContext().getColor(R.color.sud_color_surface_container_high));
                    viewBinding3.getCardIndicatorView().setIndicatorColor(viewBinding3.getCardIndicatorView().getContext().getColor(R.color.sud_color_primary));
                    setBitmapAndVisibility(viewBinding3.getCardIconView(), bottomSheetCardIcon, viewBinding3.getCardIconView().getContext().getColor(R.color.sud_color_primary), !bottomSheetCardShowIndicator);
                    viewBinding3.getCardTitleView().setTextColor(viewBinding3.getCardTitleView().getContext().getColor(R.color.sud_color_on_surface));
                    viewBinding3.getCardDescriptionView().setTextColor(viewBinding3.getCardDescriptionView().getContext().getColor(R.color.sud_color_on_surface));
                }
            }
            setTextAndVisibility(viewBinding.getDismissButton(), setupProgressUiData.getBottomSheetButtonText());
        }
    }

    public static void setBitmapAndVisibility(ImageView imageView, Bitmap bitmap, int i, boolean z) {
        if (bitmap != null) {
            imageView.setImageBitmap(bitmap);
        }
        if (i == 0) {
            imageView.clearColorFilter();
        } else {
            imageView.setColorFilter(i, PorterDuff.Mode.SRC_IN);
        }
        imageView.setVisibility((bitmap == null || !z) ? 8 : 0);
    }

    public static void setTextAndVisibility(TextView textView, String str) {
        if (str != null && str.length() != 0) {
            textView.setText(str);
        }
        textView.setVisibility((str == null || str.length() == 0) ? 8 : 0);
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialog, androidx.appcompat.app.AppCompatDialog, androidx.activity.ComponentDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.sud_setup_progress_bottom_sheet);
        View viewFindViewById = findViewById(R.id.sud_setup_progress_bottom_sheet);
        if (viewFindViewById == null) {
            Path$$ExternalSyntheticBUOutline0.m$1("Required value was null.");
            return;
        }
        ViewBinding viewBinding = new ViewBinding(viewFindViewById);
        Button dismissButton = viewBinding.getDismissButton();
        SetupProgressBottomSheet$$ExternalSyntheticLambda0 setupProgressBottomSheet$$ExternalSyntheticLambda0 = new SetupProgressBottomSheet$$ExternalSyntheticLambda0();
        setupProgressBottomSheet$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        dismissButton.setOnClickListener(setupProgressBottomSheet$$ExternalSyntheticLambda0);
        this.binding = viewBinding;
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialog, android.app.Dialog, android.view.Window.Callback
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.binding = null;
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialog, androidx.activity.ComponentDialog, android.app.Dialog
    public final void onStart() {
        View root;
        super.onStart();
        ViewBinding viewBinding = this.binding;
        LifecycleOwner lifecycleOwner = (viewBinding == null || (root = viewBinding.getRoot()) == null) ? null : ViewTreeLifecycleOwner.get(root);
        if (lifecycleOwner == null) {
            logger.e("ViewLifecycleOwner is null. Not observing ViewModel.");
        } else {
            BuildersKt.launch$default(LifecycleOwnerKt.getLifecycleScope(lifecycleOwner), null, null, new SetupProgressBottomSheet$setupViewModelObservation$1(lifecycleOwner, this, null), 3);
        }
    }
}
