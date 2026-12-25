package com.android.systemui.complication;

import android.text.format.DateFormat;
import android.view.View;
import android.widget.TextClock;
import com.android.internal.logging.UiEventLogger;
import com.android.systemui.complication.Complication;
import com.android.systemui.complication.dagger.DreamClockTimeComplicationComponent;
import com.android.systemui.dreams.DreamOverlayStateController;
import com.android.systemui.shared.condition.Monitor;
import com.android.systemui.util.ViewController;
import com.android.systemui.util.condition.ConditionalCoreStartable;
import javax.inject.Provider;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public class DreamClockTimeComplication implements Complication {
    public final DreamClockTimeComplicationComponent.Factory mComponentFactory;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public class DreamClockTimeViewController extends ViewController {
        public DreamClockTimeViewController(TextClock textClock, UiEventLogger uiEventLogger) {
            super(textClock);
        }

        @Override // com.android.systemui.util.ViewController
        public final void onViewAttached() {
        }

        @Override // com.android.systemui.util.ViewController
        public final void onViewDetached() {
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public class DreamClockTimeViewHolder implements Complication.ViewHolder {
        public final Provider mLayoutParamsProvider;
        public final TextClock mView;

        public DreamClockTimeViewHolder(TextClock textClock, Provider provider, DreamClockTimeViewController dreamClockTimeViewController) {
            this.mView = textClock;
            this.mLayoutParamsProvider = provider;
            dreamClockTimeViewController.init();
            String bestDateTimePattern = DateFormat.getBestDateTimePattern(textClock.getTextLocale(), textClock.is24HourModeEnabled() ? "Hm" : "hm");
            textClock.setContentDescriptionFormat12Hour(bestDateTimePattern);
            textClock.setContentDescriptionFormat24Hour(bestDateTimePattern);
        }

        @Override // com.android.systemui.complication.Complication.ViewHolder
        public /* bridge */ /* synthetic */ int getCategory() {
            return super.getCategory();
        }

        @Override // com.android.systemui.complication.Complication.ViewHolder
        public ComplicationLayoutParams getLayoutParams() {
            return (ComplicationLayoutParams) this.mLayoutParamsProvider.get();
        }

        @Override // com.android.systemui.complication.Complication.ViewHolder
        public View getView() {
            return this.mView;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public class Registrant extends ConditionalCoreStartable {
        public final DreamClockTimeComplication mComplication;
        public final DreamOverlayStateController mDreamOverlayStateController;

        public Registrant(DreamOverlayStateController dreamOverlayStateController, DreamClockTimeComplication dreamClockTimeComplication, Monitor monitor) {
            super(monitor);
            this.mDreamOverlayStateController = dreamOverlayStateController;
            this.mComplication = dreamClockTimeComplication;
        }

        @Override // com.android.systemui.util.condition.ConditionalCoreStartable
        public final void onStart() {
            this.mDreamOverlayStateController.addComplication(this.mComplication);
        }
    }

    public DreamClockTimeComplication(DreamClockTimeComplicationComponent.Factory factory) {
        this.mComponentFactory = factory;
    }

    @Override // com.android.systemui.complication.Complication
    public final Complication.ViewHolder createView() {
        return this.mComponentFactory.create().getViewHolder();
    }

    @Override // com.android.systemui.complication.Complication
    public int getRequiredTypeAvailability() {
        return 1;
    }
}
