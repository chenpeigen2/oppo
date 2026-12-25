package com.oplus;

import android.app.AlarmManager;
import android.content.Context;
import android.os.Handler;
import android.os.SystemClock;
import android.util.Log;
import com.oplus.util.OplusTrackProxyUtil;
import com.oplus.zoom.ZoomTrack;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OplusTrackManager implements AlarmManager.OnAlarmListener {
    public static final ArrayList mArrays = new ArrayList();
    public static volatile OplusTrackManager sInstance;
    public AlarmManager mAlarmManger;
    public Context mContext;
    public Handler mHandler;
    public ScheduleTimeTask mScheduleTimeTask;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class ScheduleTimeTask implements Runnable {
        public /* synthetic */ OplusTrackManager this$0;

        @Override // java.lang.Runnable
        public final void run() {
            OplusTrackManager oplusTrackManager = this.this$0;
            oplusTrackManager.mAlarmManger.setExact(2, SystemClock.elapsedRealtime() + 86400000, "track_set_event", oplusTrackManager, oplusTrackManager.mHandler);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface TrackListener {
        String getEventGroup();

        Map<String, Map<String, String>> getEventMaps();

        String getTrackAppId();

        void setTrackEvent(String str, String str2, String str3, Map map);
    }

    public static OplusTrackManager getInstance(Context context, Handler handler) {
        if (sInstance == null) {
            synchronized (OplusTrackManager.class) {
                try {
                    if (sInstance == null) {
                        OplusTrackManager oplusTrackManager = new OplusTrackManager();
                        oplusTrackManager.mContext = context;
                        oplusTrackManager.mHandler = handler;
                        oplusTrackManager.mAlarmManger = (AlarmManager) context.getSystemService("alarm");
                        ScheduleTimeTask scheduleTimeTask = new ScheduleTimeTask();
                        scheduleTimeTask.this$0 = oplusTrackManager;
                        VarHandle.storeStoreFence();
                        oplusTrackManager.mScheduleTimeTask = scheduleTimeTask;
                        sInstance = oplusTrackManager;
                    }
                } finally {
                }
            }
        }
        return sInstance;
    }

    public final void addTrackListener(TrackListener trackListener) {
        if (trackListener == null) {
            return;
        }
        ArrayList arrayList = mArrays;
        synchronized (arrayList) {
            if (arrayList.size() == 0) {
                if (this.mHandler.hasCallbacks(this.mScheduleTimeTask)) {
                    this.mHandler.removeCallbacks(this.mScheduleTimeTask);
                }
                this.mHandler.post(this.mScheduleTimeTask);
            }
            arrayList.add(trackListener);
        }
    }

    @Override // android.app.AlarmManager.OnAlarmListener
    public final void onAlarm() {
        ArrayList arrayList = mArrays;
        synchronized (arrayList) {
            try {
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    uploadTrackEvent((TrackListener) obj);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (this.mHandler.hasCallbacks(this.mScheduleTimeTask)) {
            this.mHandler.removeCallbacks(this.mScheduleTimeTask);
        }
        this.mHandler.post(this.mScheduleTimeTask);
    }

    public final void uploadTrackEvent(TrackListener trackListener) {
        if (!(trackListener instanceof ZoomTrack)) {
            for (String str : trackListener.getEventMaps().keySet()) {
                OplusTrackProxyUtil.onCommonWindowManager(this.mContext, trackListener.getTrackAppId(), trackListener.getEventGroup(), str, trackListener.getEventMaps().get(str));
                Log.d(com.oplus.flashback.manager.OplusTrackManager.TAG, "uploadTrackEvent: evenMap = " + trackListener.getEventMaps().get(str));
            }
            return;
        }
        Set<String> setKeySet = trackListener.getEventMaps().keySet();
        HashMap map = new HashMap();
        for (String str2 : setKeySet) {
            if (trackListener.getEventMaps().get(str2) != null && trackListener.getEventMaps().get(str2).get("type") != null) {
                map.put(str2, trackListener.getEventMaps().get(str2).get("status"));
            }
        }
        OplusTrackProxyUtil.onCommonWindowManager(this.mContext, trackListener.getTrackAppId(), trackListener.getEventGroup(), "floatwindow_button", map);
        Log.d(com.oplus.flashback.manager.OplusTrackManager.TAG, "uploadZoomTrackEvent: eventId=" + trackListener.getEventGroup() + ", eventMap = " + map);
    }
}
