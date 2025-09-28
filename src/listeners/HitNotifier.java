package listeners;

/**
 * An interface for objects that can notify registered listeners about hit events.
 * Classes implementing this interface provide functionality for adding and
 * removing {@code HitListener} instances, enabling them to receive notifications
 * when a hit event occurs.
 */
public interface HitNotifier {
    /**
     * Adds a {@code HitListener} to this notifier. The listener will be notified
     * of hit events when they occur.
     *
     * @param hl the {@code HitListener} to be added for receiving notifications
     *           about hit events
     */
    void  addHitListener(HitListener  hl);

    /**
     * Removes a {@code HitListener} from this notifier. The listener will no longer
     * receive notifications about hit events.
     *
     * @param hl the {@code HitListener} to be removed from receiving notifications
     *           about hit events
     */
    void  removeHitListener(HitListener  hl);
}
