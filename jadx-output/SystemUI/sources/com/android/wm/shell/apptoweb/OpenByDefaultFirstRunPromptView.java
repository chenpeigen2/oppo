package com.android.wm.shell.apptoweb;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.Html;
import android.util.AttributeSet;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.android.wm.shell.R;
import com.android.wm.shell.compatui.DialogContainerSupplier;
import com.android.wm.shell.shared.TypefaceUtils;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class OpenByDefaultFirstRunPromptView extends ConstraintLayout implements DialogContainerSupplier {
    private Button askMeLaterButton;
    private Drawable backgroundDim;
    private View dialogContainer;
    private TextView dialogTitle;
    private Button openInAppButton;
    private Button openInBrowserButton;

    public /* synthetic */ OpenByDefaultFirstRunPromptView(Context context, AttributeSet attributeSet, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? 0 : i, (i3 & 8) != 0 ? 0 : i2);
    }

    private final void setupA11yTraversal() {
        TextView textView = this.dialogTitle;
        if (textView == null) {
            textView = null;
        }
        textView.setAccessibilityTraversalAfter(R.id.ask_me_later_button);
        TextView textView2 = this.dialogTitle;
        if (textView2 == null) {
            textView2 = null;
        }
        textView2.setAccessibilityTraversalBefore(R.id.open_in_browser_button);
        Button button = this.openInBrowserButton;
        if (button == null) {
            button = null;
        }
        button.setAccessibilityTraversalAfter(R.id.title);
        Button button2 = this.openInBrowserButton;
        if (button2 == null) {
            button2 = null;
        }
        button2.setAccessibilityTraversalBefore(R.id.open_in_app_button);
        Button button3 = this.openInAppButton;
        if (button3 == null) {
            button3 = null;
        }
        button3.setAccessibilityTraversalAfter(R.id.open_in_browser_button);
        Button button4 = this.openInAppButton;
        if (button4 == null) {
            button4 = null;
        }
        button4.setAccessibilityTraversalBefore(R.id.ask_me_later_button);
        Button button5 = this.askMeLaterButton;
        if (button5 == null) {
            button5 = null;
        }
        button5.setAccessibilityTraversalAfter(R.id.open_in_app_button);
        Button button6 = this.askMeLaterButton;
        (button6 != null ? button6 : null).setAccessibilityTraversalBefore(R.id.title);
    }

    public final void bindAppName(CharSequence charSequence) {
        TextView textView = this.dialogTitle;
        if (textView == null) {
            textView = null;
        }
        textView.setText(Html.fromHtml(getContext().getResources().getString(R.string.open_by_default_splash_dialog_title_text, Html.escapeHtml(charSequence))));
    }

    @Override // com.android.wm.shell.compatui.DialogContainerSupplier
    public Drawable getBackgroundDimDrawable() {
        Drawable drawable = this.backgroundDim;
        if (drawable == null) {
            return null;
        }
        return drawable;
    }

    @Override // com.android.wm.shell.compatui.DialogContainerSupplier
    public View getDialogContainerView() {
        View view = this.dialogContainer;
        if (view == null) {
            return null;
        }
        return view;
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        setAccessibilityPaneTitle(getContext().getString(R.string.open_by_default_settings_text));
        View viewRequireViewById = requireViewById(R.id.dialog_container);
        this.dialogContainer = viewRequireViewById;
        if (viewRequireViewById == null) {
            viewRequireViewById = null;
        }
        this.dialogTitle = (TextView) viewRequireViewById.requireViewById(R.id.title);
        View view = this.dialogContainer;
        if (view == null) {
            view = null;
        }
        this.openInBrowserButton = (Button) view.requireViewById(R.id.open_in_browser_button);
        View view2 = this.dialogContainer;
        if (view2 == null) {
            view2 = null;
        }
        this.openInAppButton = (Button) view2.requireViewById(R.id.open_in_app_button);
        View view3 = this.dialogContainer;
        if (view3 == null) {
            view3 = null;
        }
        this.askMeLaterButton = (Button) view3.requireViewById(R.id.ask_me_later_button);
        Drawable drawableMutate = getBackground().mutate();
        this.backgroundDim = drawableMutate;
        if (drawableMutate == null) {
            drawableMutate = null;
        }
        drawableMutate.setAlpha(128);
        TypefaceUtils.Companion companion = TypefaceUtils.Companion;
        TextView textView = this.dialogTitle;
        TypefaceUtils.Companion.setTypeface$default(companion, textView == null ? null : textView, TypefaceUtils.FontFamily.GSF_HEADLINE_SMALL, 0, 4, null);
        Button button = this.openInAppButton;
        Button button2 = button == null ? null : button;
        TypefaceUtils.FontFamily fontFamily = TypefaceUtils.FontFamily.GSF_LABEL_LARGE;
        TypefaceUtils.Companion.setTypeface$default(companion, button2, fontFamily, 0, 4, null);
        Button button3 = this.openInBrowserButton;
        TypefaceUtils.Companion.setTypeface$default(companion, button3 == null ? null : button3, fontFamily, 0, 4, null);
        setupA11yTraversal();
    }

    public final void setAskMeLaterButtonClickListener(Function1 function1) {
        Button button = this.askMeLaterButton;
        if (button == null) {
            button = null;
        }
        button.setOnClickListener(new OpenByDefaultFirstRunPromptView$sam$android_view_View_OnClickListener$0(function1));
    }

    public final void setDismissOnClickListener(Function1 function1) {
        setOnClickListener(new OpenByDefaultFirstRunPromptView$sam$android_view_View_OnClickListener$0(function1));
        View view = this.dialogContainer;
        if (view == null) {
            view = null;
        }
        view.setOnClickListener(new View.OnClickListener() { // from class: com.android.wm.shell.apptoweb.OpenByDefaultFirstRunPromptView.setDismissOnClickListener.1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
            }
        });
    }

    public final void setOpenInAppButtonClickListener(Function1 function1) {
        Button button = this.openInAppButton;
        if (button == null) {
            button = null;
        }
        button.setOnClickListener(new OpenByDefaultFirstRunPromptView$sam$android_view_View_OnClickListener$0(function1));
    }

    public final void setOpenInBrowserButtonClickListener(Function1 function1) {
        Button button = this.openInBrowserButton;
        if (button == null) {
            button = null;
        }
        button.setOnClickListener(new OpenByDefaultFirstRunPromptView$sam$android_view_View_OnClickListener$0(function1));
    }

    public OpenByDefaultFirstRunPromptView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, null);
    }

    public OpenByDefaultFirstRunPromptView(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0, 8, null);
    }

    public OpenByDefaultFirstRunPromptView(Context context) {
        this(context, null, 0, 0, 14, null);
    }

    public OpenByDefaultFirstRunPromptView(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
    }
}
