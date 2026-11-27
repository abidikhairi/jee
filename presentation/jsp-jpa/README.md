# JSP & JPA

A 15-slide lecture for students (in French): how JSP works, Expression Language,
JSTL, tag files, JPA entities and relationships, `EntityManager`, the entity
lifecycle, JPQL, lazy loading and N+1, and exercises. Examples come from the
[`mission-control`](../../mission-control) project.

Built with [Marp](https://marp.app/) from `slides.md` (same theme as
[`../resume`](../resume)).

## Regenerate

```bash
npm i -g @marp-team/marp-cli

marp slides.md --allow-local-files --html -o slides.html
marp slides.md --allow-local-files --pdf  -o slides.pdf
marp slides.md --allow-local-files --pptx -o slides.pptx
```
