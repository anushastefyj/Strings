from django.shortcuts import render, redirect, get_object_or_404
from .models import Recipe
from django.http import HttpResponse
from django.template.loader import get_template
from xhtml2pdf import pisa

def home(request):
    return render(request, 'home.html')


def recipes(request):
    if request.method == 'POST':
        Recipe.objects.create(
            recipe_name=request.POST.get('recipe_name'),
            recipe_description=request.POST.get('recipe_description'),
            recipe_image=request.FILES.get('recipe_image')
        )
        return redirect('/')

    queryset = Recipe.objects.all()
    search = request.GET.get('search')
    if search:
        queryset = queryset.filter(recipe_name__icontains=search)

    return render(request, 'recipes.html', {'recipes': queryset})


def update_recipe(request, id):
    recipe = get_object_or_404(Recipe, id=id)

    if request.method == 'POST':
        recipe.recipe_name = request.POST.get('recipe_name')
        recipe.recipe_description = request.POST.get('recipe_description')
        if request.FILES.get('recipe_image'):
            recipe.recipe_image = request.FILES.get('recipe_image')
        recipe.save()
        return redirect('/')

    return render(request, 'update_recipe.html', {'recipe': recipe})


def delete_recipe(request, id):
    recipe = get_object_or_404(Recipe, id=id)
    recipe.delete()
    return redirect('/')


def generate_pdf(request):
    template = get_template('pdf_template.html')
    html = template.render({
        'title': 'Recipe Report',
        'message': 'PDF generated successfully'
    })

    response = HttpResponse(content_type='application/pdf')
    response['Content-Disposition'] = 'inline; filename="recipes.pdf"'

    pisa.CreatePDF(html, dest=response)
    return response
