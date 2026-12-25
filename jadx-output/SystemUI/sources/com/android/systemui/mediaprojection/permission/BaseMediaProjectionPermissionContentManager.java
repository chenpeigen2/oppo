package com.android.systemui.mediaprojection.permission;

import android.view.View;
import android.view.ViewStub;
import android.widget.AdapterView;
import android.widget.Spinner;
import android.widget.SpinnerAdapter;
import android.widget.TextView;
import com.android.systemui.R;
import com.android.systemui.mediaprojection.MediaProjectionMetricsLogger;
import java.lang.invoke.VarHandle;
import java.util.Iterator;
import java.util.List;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public class BaseMediaProjectionPermissionContentManager implements AdapterView.OnItemSelectedListener {
    private final String appName;
    public View containerView;
    public final int defaultSelectedMode;
    public final int hostUid;
    private final MediaProjectionMetricsLogger mediaProjectionMetricsLogger;
    public Spinner screenShareModeSpinner;
    private final List<ScreenShareOption> screenShareOptions;
    private ScreenShareOption selectedScreenShareOption;
    public boolean shouldLogCancel;
    public TextView startButton;
    public TextView warning;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.mediaprojection.permission.BaseMediaProjectionPermissionContentManager$setStartButtonOnClickListener$1, reason: invalid class name */
    public final class AnonymousClass1 implements View.OnClickListener {
        public /* synthetic */ View.OnClickListener $listener;
        public /* synthetic */ BaseMediaProjectionPermissionContentManager this$0;

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            this.this$0.shouldLogCancel = false;
            View.OnClickListener onClickListener = this.$listener;
            if (onClickListener != null) {
                onClickListener.onClick(view);
            }
        }
    }

    public BaseMediaProjectionPermissionContentManager(List<ScreenShareOption> list, String str, int i, MediaProjectionMetricsLogger mediaProjectionMetricsLogger, int i2) {
        this.screenShareOptions = list;
        this.appName = str;
        this.hostUid = i;
        this.mediaProjectionMetricsLogger = mediaProjectionMetricsLogger;
        this.defaultSelectedMode = i2;
        for (ScreenShareOption screenShareOption : list) {
            if (screenShareOption.getMode() == this.defaultSelectedMode) {
                this.selectedScreenShareOption = screenShareOption;
                this.shouldLogCancel = true;
                return;
            }
        }
        LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m("Collection contains no element matching the predicate.");
        throw null;
    }

    private final String getStartButtonText() {
        return getContainerView().getContext().getString(this.selectedScreenShareOption.getStartButtonText());
    }

    private final String getWarningText() {
        return getContainerView().getContext().getString(this.selectedScreenShareOption.getWarningText(), this.appName);
    }

    public void bind(View view) {
        setContainerView(view);
        this.warning = (TextView) getContainerView().requireViewById(R.id.text_warning);
        this.startButton = (TextView) getContainerView().requireViewById(android.R.id.button1);
        for (ScreenShareOption screenShareOption : this.screenShareOptions) {
            if (screenShareOption.getMode() == this.defaultSelectedMode) {
                this.selectedScreenShareOption = screenShareOption;
                TextView textView = this.warning;
                if (textView == null) {
                    textView = null;
                }
                textView.setText(getWarningText());
                TextView textView2 = this.startButton;
                if (textView2 == null) {
                    textView2 = null;
                }
                textView2.setText(getStartButtonText());
                OptionsAdapter optionsAdapter = new OptionsAdapter(getContainerView().getContext(), this.screenShareOptions);
                Spinner spinner = (Spinner) getContainerView().requireViewById(R.id.screen_share_mode_options);
                this.screenShareModeSpinner = spinner;
                if (spinner == null) {
                    spinner = null;
                }
                spinner.setAdapter((SpinnerAdapter) optionsAdapter);
                Spinner spinner2 = this.screenShareModeSpinner;
                if (spinner2 == null) {
                    spinner2 = null;
                }
                spinner2.setOnItemSelectedListener(this);
                Spinner spinner3 = this.screenShareModeSpinner;
                if (spinner3 == null) {
                    spinner3 = null;
                }
                spinner3.setAccessibilityDelegate(new BaseMediaProjectionPermissionContentManager$initScreenShareSpinner$1());
                Spinner spinner4 = this.screenShareModeSpinner;
                if (spinner4 == null) {
                    spinner4 = null;
                }
                spinner4.setLongClickable(false);
                Iterator<ScreenShareOption> it = this.screenShareOptions.iterator();
                int i = 0;
                while (true) {
                    if (!it.hasNext()) {
                        i = -1;
                        break;
                    } else if (it.next().getMode() == this.defaultSelectedMode) {
                        break;
                    } else {
                        i++;
                    }
                }
                Spinner spinner5 = this.screenShareModeSpinner;
                (spinner5 != null ? spinner5 : null).setSelection(i, false);
                Integer optionsViewLayoutId = getOptionsViewLayoutId();
                if (optionsViewLayoutId == null) {
                    return;
                }
                ViewStub viewStub = (ViewStub) getContainerView().requireViewById(R.id.options_stub);
                viewStub.setLayoutResource(optionsViewLayoutId.intValue());
                viewStub.inflate();
                return;
            }
        }
        LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m("Collection contains no element matching the predicate.");
    }

    public final View getContainerView() {
        View view = this.containerView;
        if (view != null) {
            return view;
        }
        return null;
    }

    public final int getDefaultSelectedMode() {
        return this.defaultSelectedMode;
    }

    public Integer getOptionsViewLayoutId() {
        return null;
    }

    public final ScreenShareOption getSelectedScreenShareOption() {
        return this.selectedScreenShareOption;
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public void onItemSelected(AdapterView<?> adapterView, View view, int i, long j) {
        this.selectedScreenShareOption = this.screenShareOptions.get(i);
        TextView textView = this.warning;
        if (textView == null) {
            textView = null;
        }
        textView.setText(getWarningText());
        TextView textView2 = this.startButton;
        (textView2 != null ? textView2 : null).setText(getStartButtonText());
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public void onNothingSelected(AdapterView<?> adapterView) {
    }

    public final void setContainerView(View view) {
        this.containerView = view;
    }

    public final void setSelectedScreenShareOption(ScreenShareOption screenShareOption) {
        this.selectedScreenShareOption = screenShareOption;
    }

    public final void setStartButtonOnClickListener(View.OnClickListener onClickListener) {
        TextView textView = this.startButton;
        if (textView == null) {
            textView = null;
        }
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        anonymousClass1.$listener = onClickListener;
        VarHandle.storeStoreFence();
        textView.setOnClickListener(anonymousClass1);
    }

    public final void unbind() {
        if (this.shouldLogCancel) {
            this.mediaProjectionMetricsLogger.notifyProjectionRequestCancelled(this.hostUid);
            this.shouldLogCancel = false;
        }
    }
}
