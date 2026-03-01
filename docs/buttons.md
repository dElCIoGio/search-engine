# Button Components

Reusable button fragments defined in `src/main/resources/templates/components.html`.

Each button can render as an `<a>` tag (for page navigation) or a `<button>` tag (for HTMX GET/POST requests), while keeping the same visual style.

## Fragment Signature

All button types share the same signature:

```
buttonType(text, url, action, target)
```

| Parameter | Type     | Description                                                                                   |
|-----------|----------|-----------------------------------------------------------------------------------------------|
| `text`    | `String` | The label displayed on the button.                                                            |
| `url`     | `String` | The URL to navigate to or send the request to.                                                |
| `action`  | `String` | Determines the rendered element: `'link'`, `'get'`, or `'post'`.                              |
| `target`  | `String` | HTMX target selector (e.g. `'#main'`). Pass `null` to use the default. Ignored for `'link'`.  |

### Action values

| Value    | Renders as                  | Behavior                                      |
|----------|-----------------------------|-----------------------------------------------|
| `'link'` | `<a href="...">`            | Full page navigation to the URL.              |
| `'get'`  | `<button hx-get="...">`     | HTMX GET request, swaps the target element.   |
| `'post'` | `<button hx-post="...">`    | HTMX POST request, swaps the target element.  |

### Default HTMX targets

When `target` is `null`, each button type falls back to its own default:

| Button type   | Default target |
|---------------|----------------|
| `primary`     | `#main`        |
| `secondary`   | `#content`     |
| `outline`     | `#content`     |
| `ghost`       | `#content`     |
| `destructive` | `#content`     |
| `link`        | `#content`     |

## Available Button Types

### Primary

Black background, white text.

```html
<div th:replace="components :: primaryButton('Save', '/save', 'post', null)"></div>
```

### Secondary

Light gray background, black text.

```html
<div th:replace="components :: secondaryButton('Cancel', '/home', 'link', null)"></div>
```

### Outline

White background with a border.

```html
<div th:replace="components :: outlineButton('Details', '/items/1', 'get', '#sidebar')"></div>
```

### Ghost

White background, no border. Subtle hover effect.

```html
<div th:replace="components :: ghostButton('Settings', '/settings', 'link', null)"></div>
```

### Destructive

Red background, red text. Use for dangerous actions.

```html
<div th:replace="components :: destructiveButton('Delete', '/items/1', 'post', '#result')"></div>
```

### Link

Minimal style, text only with underline on hover.

```html
<div th:replace="components :: linkButton('Learn more', '/about', 'link', null)"></div>
```

## Examples

### Navigate to another page

Renders an `<a>` tag. The user leaves the current page entirely.

```html
<div th:replace="components :: primaryButton('Go to Dashboard', '/dashboard', 'link', null)"></div>
```

### Load content with HTMX GET

Renders a `<button>` that fetches HTML and swaps it into the default target.

```html
<div th:replace="components :: secondaryButton('Load Users', '/users', 'get', null)"></div>
```

### Submit data with HTMX POST

Renders a `<button>` that sends a POST request and swaps the response into a custom target.

```html
<div th:replace="components :: destructiveButton('Remove Item', '/cart/remove', 'post', '#cart-items')"></div>
```
