package com.oplus.drs.statistics.record;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.util.Base64;
import com.oplus.drs.statistics.data.TrackEvent;
import com.oplus.drs.statistics.util.LogUtil;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Map;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class ServiceRecorder implements IRecorder {
    public static final String DCS_PKG_NAME;
    public static final String DCS_SERVICE_NAME;

    static {
        byte[] bArrDecode = Base64.decode("Y29tLm5lYXJtZS5zdGF0aXN0aWNzLnJvbQ==", 0);
        Charset charset = StandardCharsets.UTF_8;
        DCS_PKG_NAME = new String(bArrDecode, charset);
        DCS_SERVICE_NAME = new String(Base64.decode("Y29tLm5lYXJtZS5zdGF0aXN0aWNzLnJvbS5zZXJ2aWNlLlJlY2VpdmVyU2VydmljZQ==", 0), charset);
    }

    public static Intent getIntent(TrackEvent trackEvent) {
        Intent intent = new Intent();
        intent.setComponent(new ComponentName(DCS_PKG_NAME, DCS_SERVICE_NAME));
        for (Map.Entry<String, Object> entry : trackEvent.getTrackInfo().entrySet()) {
            String key = entry.getKey();
            Object value = entry.getValue();
            if (value instanceof String) {
                intent.putExtra(key, (String) value);
            } else if (value instanceof Integer) {
                intent.putExtra(key, (Integer) value);
            } else if (value instanceof Long) {
                intent.putExtra(key, (Long) value);
            } else if (value instanceof Boolean) {
                intent.putExtra(key, (Boolean) value);
            }
        }
        return intent;
    }

    @Override // com.oplus.drs.statistics.record.IRecorder
    public final void addTrackEvent(Context context, String str, TrackEvent trackEvent) {
        if (trackEvent == null || context == null) {
            LogUtil.d("ServiceRecorder", "add Task failed: bean or context is null. context=" + context);
        } else {
            try {
                context.startService(getIntent(trackEvent));
            } catch (Exception e) {
                LogUtil.w("ServiceRecorder", "startService exception=" + e);
            }
        }
    }
}
