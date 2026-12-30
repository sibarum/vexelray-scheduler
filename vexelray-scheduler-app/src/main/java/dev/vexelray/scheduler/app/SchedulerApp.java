package dev.vexelray.scheduler.app;

import dev.vexelray.framework.api.VexelApp;
import dev.vexelray.framework.automation.AutomationStarter;

/**
 * The application declaration: {@link Scheduler}'s facts, plus {@link AutomationStarter}, the automation sockets
 * (remote control and diagnostics), in every build, the release one included.
 *
 * <p>The sockets are off unless the launch asks ({@code --automation}, {@code VEXELRAY_AUTOMATION}) or a person
 * switches them on from the title bar's plug, and loopback-only when they are on, because remote control hands
 * whoever reaches it full control of the application's input. The plug's lamps show each one's port open or not and
 * anything connected now or earlier; {@code --automation.available=none} leaves them out of a run altogether. The
 * processor generates {@code SchedulerAppWiring} from this.
 *
 * <p>{@code icon} is the mark the window wears and the executable has, which the build makes from its drawing in
 * {@code src/main/rc}; see the README, <i>The icon</i>.
 */
@VexelApp(name = Scheduler.APP, title = Scheduler.TITLE, width = Scheduler.W, height = Scheduler.H,
        icon = Scheduler.ICON, starters = AutomationStarter.class)
final class SchedulerApp {

    private SchedulerApp() {
    }
}
