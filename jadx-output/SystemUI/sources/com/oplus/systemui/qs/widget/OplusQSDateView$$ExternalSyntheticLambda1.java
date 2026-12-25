package com.oplus.systemui.qs.widget;

import com.oplus.systemui.keyguard.clock.WeatherInfoParseHelper;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Locale;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final /* synthetic */ class OplusQSDateView$$ExternalSyntheticLambda1 implements Consumer {
    public /* synthetic */ OplusQSDateView f$0;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        OplusQSDateView oplusQSDateView = this.f$0;
        WeatherInfoParseHelper.TimeInfo timeInfo = (WeatherInfoParseHelper.TimeInfo) obj;
        if (timeInfo != null) {
            int i = OplusQSDateView.$r8$clinit;
            oplusQSDateView.setText(timeInfo.getDateInfo());
            return;
        }
        if (oplusQSDateView.mDateFormat == null) {
            oplusQSDateView.mDateFormat = DateTimeFormatter.ofPattern(oplusQSDateView.mDatePattern, Locale.getDefault());
        }
        String str = LocalDateTime.now().format(oplusQSDateView.mDateFormat);
        if (str.equals(oplusQSDateView.mLastText)) {
            return;
        }
        oplusQSDateView.setText(str);
        oplusQSDateView.mLastText = str;
    }
}
