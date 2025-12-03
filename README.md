# LuckPermsPlaceholders (Allay)

Optional plugin which provides LuckPerms placeholders for Allay's PlaceholderAPI

## Install

- Download .jar file from [release](https://github.com/AllayMC/LuckPermsPlaceholders/releases)
- Put it into `plugins` folder
- Restart the server, enjoy!

## Available Placeholders

For placeholders with an **argument**, the argument must be included at the end of the placeholder separated by an underscore (`_`).

For example, the `{luckperms|meta}` placeholder requires a `<meta key>` argument. Assuming the meta key is e.g. *home*, the full placeholder would be `{luckperms|meta_home}`.

| Placeholder                                      | Argument                     | Description                                                                                                                                      |
|--------------------------------------------------|------------------------------|--------------------------------------------------------------------------------------------------------------------------------------------------|
| `{luckperms\|prefix}`                            |                              | Returns the player's prefix                                                                                                                      |
| `{luckperms\|suffix}`                            |                              | Returns the players suffix                                                                                                                       |
| `{luckperms\|meta}`                              | `<meta key>`                 | Returns a single value for the given meta key                                                                                                    |
| `{luckperms\|meta_all}`                          | `<meta key>`                 | Returns all assigned values for the given meta key                                                                                               |
| `{luckperms\|prefix_element}`                    | `<element>`                  | Returns a prefix element using the given "meta stack" element definition. See [Prefix Stacking](Prefix-&-Suffix-Stacking)                        |
| `{luckperms\|suffix_element}`                    | `<element>`                  | Returns a suffix element using the given "meta stack" element definition. See [Prefix Stacking](Prefix-&-Suffix-Stacking)                        |
| `{luckperms\|context}`                           | `[context key]` (*optional*) | Returns all of the players current contexts. If a key is given as an argument, then only the values corresponding to the given key are returned. |
| `{luckperms\|groups}`                            |                              | Returns a list of the groups directly inherited by the player.                                                                                   |
| `{luckperms\|inherited_groups}`                  |                              | Returns a list of all of the groups inherited (directly or indirectly) by the player.                                                            |
| `{luckperms\|primary_group_name}`                |                              | Returns the name of the player's primary group.                                                                                                  |
| `{luckperms\|has_permission}`                    | `<permission>`               | Returns if the player directly has the exact given permission (not the same as a permission check!)                                              |
| `{luckperms\|inherits_permission}`               | `<permission>`               | Returns if the player inherits the exact given permission (not the same as a permission check!)                                                  |
| `{luckperms\|check_permission}`                  | `<permission>`               | Returns the result of a permission check for the given permission on the player.                                                                 |
| `{luckperms\|in_group}`                          | `<group>`                    | Returns if the player is directly a member of the given group.                                                                                   |
| `{luckperms\|inherits_group}`                    | `<group>`                    | Returns if the player is a direct or indirect member of the given group.                                                                         |
| `{luckperms\|on_track}`                          | `<track>`                    | Returns if the player's "primary group" is on this track. (*deprecated - avoid relying on primary groups, use the placeholder below instead!*)   |
| `{luckperms\|has_groups_on_track}`               | `<track>`                    | Returns if any of the groups the player is directly a member of is on the given track.                                                           |
| `{luckperms\|highest_group_by_weight}`           |                              | Returns the name of the players highest weighted group, *not including* groups they indirectly inherit from others.                              |
| `{luckperms\|lowest_group_by_weight}`            |                              | Returns the name of the players lowest weighted group, *not including* groups they indirectly inherit from others.                               |
| `{luckperms\|highest_inherited_group_by_weight}` |                              | Returns the name of the players highest weighted group, *including* groups they indirectly inherit from others.                                  |
| `{luckperms\|lowest_inherited_group_by_weight}`  |                              | Returns the name of the players lowest weighted group, *including* groups they indirectly inherit from others.                                   |
| `{luckperms\|current_group_on_track}`            | `<track>`                    | If the player is currently on the given track, returns the name of the group.                                                                    |
| `{luckperms\|next_group_on_track}`               | `<track>`                    | If the player is currently on the given track, returns the name of the next group (the one they would be promoted to next).                      |
| `{luckperms\|previous_group_on_track}`           | `<track>`                    | If the player is currently on the given track, returns the name of the previous group (the one they would be demoted to next).                   |
| `{luckperms\|first_group_on_tracks}`             | `<tracks>`                   | Given a comma separated list of track names, finds the first group inherited by the player on any of the given tracks.                           |
| `{luckperms\|last_group_on_tracks}`              | `<tracks>`                   | Given a comma separated list of track names, finds the last group inherited by the player on any of the given tracks.                            |
| `{luckperms\|expiry_time}`                       | `<permission>`               | Gets the duration remaining on a temporary permission assigned directly to the player.                                                           |
| `{luckperms\|inherited_expiry_time}`             | `<permission>`               | Gets the duration remaining on a temporary permission assigned directly to or inherited by the player.                                           |
| `{luckperms\|group_expiry_time}`                 | `<group name>`               | Gets the duration remaining on a temporary group membership assigned directly to the player.                                                     |
| `{luckperms\|inherited_group_expiry_time}`       | `<group name>`               | Gets the duration remaining on a temporary group membership assigned directly to or inherited by the player.                                     |